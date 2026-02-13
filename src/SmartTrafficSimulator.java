import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class SmartTrafficSimulator extends JFrame {

    private Intersection intersection;
    private Timer timer;
    private JSlider trafficSlider;
    private GraphPanel graphPanel;
    private IntersectionPanel intersectionPanel;

    public SmartTrafficSimulator() {
        setTitle("Smart Traffic Light Optimization Simulator");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        intersection = new Intersection();

        // Control panel
        JPanel controlPanel = new JPanel();
        controlPanel.add(new JLabel("Traffic Intensity:"));

        trafficSlider = new JSlider(1, 10, 3);
        trafficSlider.setMajorTickSpacing(1);
        trafficSlider.setPaintTicks(true);
        trafficSlider.setPaintLabels(true);
        controlPanel.add(trafficSlider);

        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        controlPanel.add(startButton);
        controlPanel.add(stopButton);

        add(controlPanel, BorderLayout.NORTH);

        // Intersection view
        intersectionPanel = new IntersectionPanel(intersection);
        add(intersectionPanel, BorderLayout.CENTER);

        // Graph
        graphPanel = new GraphPanel();
        graphPanel.setPreferredSize(new Dimension(900, 150));
        add(graphPanel, BorderLayout.SOUTH);

        timer = new Timer(40, e -> updateSimulation());

        startButton.addActionListener(e -> timer.start());
        stopButton.addActionListener(e -> timer.stop());
    }

    private void updateSimulation() {
        int intensity = trafficSlider.getValue();
        intersection.generateTraffic(intensity);
        intersection.updateLearningController();

        graphPanel.addData(intersection.totalWaitTime);
        intersectionPanel.repaint();
        graphPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SmartTrafficSimulator().setVisible(true);
        });
    }
}

class Intersection {
    ArrayList<Car> northCars = new ArrayList<>();
    ArrayList<Car> southCars = new ArrayList<>();
    ArrayList<Car> eastCars = new ArrayList<>();
    ArrayList<Car> westCars = new ArrayList<>();

    int totalWaitTime = 0;

    boolean nsGreen = true;
    int greenTimer = 0;
    int greenDuration = 40;

    Random rand = new Random();

    public void generateTraffic(int intensity) {
        if (rand.nextInt(12) < intensity) northCars.add(new Car("north"));
        if (rand.nextInt(12) < intensity) southCars.add(new Car("south"));
        if (rand.nextInt(12) < intensity) eastCars.add(new Car("east"));
        if (rand.nextInt(12) < intensity) westCars.add(new Car("west"));
    }

    public void updateLearningController() {
        int nsLoad = northCars.size() + southCars.size();
        int ewLoad = eastCars.size() + westCars.size();

        if (nsLoad > ewLoad + 3) {
            greenDuration = Math.min(80, greenDuration + 1);
        } else if (ewLoad > nsLoad + 3) {
            greenDuration = Math.max(20, greenDuration - 1);
        }

        greenTimer++;
        if (greenTimer >= greenDuration) {
            nsGreen = !nsGreen;
            greenTimer = 0;
        }

        moveCars();
        accumulateWait();
    }

    private void moveCars() {
        moveLane(northCars, nsGreen);
        moveLane(southCars, nsGreen);
        moveLane(eastCars, !nsGreen);
        moveLane(westCars, !nsGreen);
    }

    private void moveLane(ArrayList<Car> cars, boolean green) {
        for (int i = cars.size() - 1; i >= 0; i--) {
            Car c = cars.get(i);

            if (green || c.passedIntersection) {
                c.move();
            } else {
                c.waitTime++;
            }

            if (c.isOffScreen()) {
                cars.remove(i);
            }
        }
    }

    private void accumulateWait() {
        for (Car c : northCars) totalWaitTime += c.waitTime;
        for (Car c : southCars) totalWaitTime += c.waitTime;
        for (Car c : eastCars) totalWaitTime += c.waitTime;
        for (Car c : westCars) totalWaitTime += c.waitTime;
    }
}

class Car {
    int x, y;
    int speed = 3;
    String direction;
    int waitTime = 0;
    boolean passedIntersection = false;

    public Car(String dir) {
        direction = dir;

        switch (dir) {
            case "north":
                x = 435;
                y = -40;
                break;
            case "south":
                x = 455;
                y = 700;
                break;
            case "east":
                x = 900;
                y = 335;
                break;
            case "west":
                x = -40;
                y = 355;
                break;
        }
    }

    public void move() {
        switch (direction) {
            case "north":
                y += speed;
                if (y > 300) passedIntersection = true;
                break;
            case "south":
                y -= speed;
                if (y < 350) passedIntersection = true;
                break;
            case "east":
                x -= speed;
                if (x < 450) passedIntersection = true;
                break;
            case "west":
                x += speed;
                if (x > 400) passedIntersection = true;
                break;
        }
    }

    public boolean isOffScreen() {
        return x < -100 || x > 1000 || y < -100 || y > 800;
    }
}

class IntersectionPanel extends JPanel {
    Intersection intersection;

    public IntersectionPanel(Intersection i) {
        this.intersection = i;
        setPreferredSize(new Dimension(900, 450));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Roads
        g.setColor(Color.DARK_GRAY);
        g.fillRect(centerX - 50, 0, 100, getHeight());
        g.fillRect(0, centerY - 50, getWidth(), 100);

        // Lane markings
        g.setColor(Color.WHITE);
        for (int i = 0; i < getHeight(); i += 20) {
            g.fillRect(centerX - 2, i, 4, 10);
        }
        for (int i = 0; i < getWidth(); i += 20) {
            g.fillRect(i, centerY - 2, 10, 4);
        }

        // Draw cars
        drawCars(g, intersection.northCars, Color.RED);
        drawCars(g, intersection.southCars, Color.BLUE);
        drawCars(g, intersection.eastCars, Color.GREEN);
        drawCars(g, intersection.westCars, Color.ORANGE);

        // Traffic light
        g.setColor(intersection.nsGreen ? Color.GREEN : Color.RED);
        g.fillOval(centerX - 10, centerY - 10, 20, 20);
    }

    private void drawCars(Graphics g, ArrayList<Car> cars, Color color) {
        g.setColor(color);
        for (Car c : cars) {
            if (c.direction.equals("north") || c.direction.equals("south")) {
                g.fillRect(c.x, c.y, 12, 24);
            } else {
                g.fillRect(c.x, c.y, 24, 12);
            }
        }
    }
}

class GraphPanel extends JPanel {
    ArrayList<Integer> data = new ArrayList<>();

    public void addData(int value) {
        data.add(value);
        if (data.size() > 300) {
            data.remove(0);
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (data.size() < 2) return;

        int width = getWidth();
        int height = getHeight();

        int max = 1;
        for (int v : data) {
            if (v > max) max = v;
        }

        for (int i = 1; i < data.size(); i++) {
            int x1 = (i - 1) * width / data.size();
            int x2 = i * width / data.size();

            int y1 = height - (data.get(i - 1) * height / max);
            int y2 = height - (data.get(i) * height / max);

            g.drawLine(x1, y1, x2, y2);
        }
    }
}
