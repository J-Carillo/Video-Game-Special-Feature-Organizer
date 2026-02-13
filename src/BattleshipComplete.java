import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;


public class BattleshipComplete extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel mainPanel = new JPanel(layout);

    TitlePanel titlePanel;
    GamePanel gamePanel;

    int playerWins = 0;
    int aiWins = 0;
    java.util.List<String> matchHistory = new ArrayList<>();

    public BattleshipComplete() {
        setTitle("Battleship Command");
        setSize(950, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        titlePanel = new TitlePanel(this);
        mainPanel.add(titlePanel, "TITLE");

        add(mainPanel);
        setVisible(true);
    }

    public void startGame() {
        gamePanel = new GamePanel(this);
        mainPanel.add(gamePanel, "GAME");
        layout.show(mainPanel, "GAME");
    }

    public void endGame(boolean playerWon, int turns) {
        if (playerWon) {
            playerWins++;
            matchHistory.add("Win in " + turns + " turns");
        } else {
            aiWins++;
            matchHistory.add("Loss in " + turns + " turns");
        }

        titlePanel.updateStats();
        layout.show(mainPanel, "TITLE");
    }

    public static void main(String[] args) {
        new BattleshipComplete();
    }
}



class TitlePanel extends JPanel implements ActionListener {

    BattleshipComplete parent;
    JButton start = new JButton("Start Game");

    JLabel scoreLabel = new JLabel();
    JTextArea historyArea = new JTextArea(8, 25);

    int shipX = 0;
    Timer timer = new Timer(30, this);

    public TitlePanel(BattleshipComplete parent) {
        this.parent = parent;
        setLayout(null);

        start.setBounds(380, 400, 180, 40);
        add(start);

        scoreLabel.setBounds(380, 460, 300, 30);
        add(scoreLabel);

        historyArea.setBounds(350, 500, 250, 120);
        historyArea.setEditable(false);
        add(historyArea);

        start.addActionListener(e -> parent.startGame());

        timer.start();
        updateStats();
    }

    public void updateStats() {
        scoreLabel.setText("Score: Player " + parent.playerWins +
                " - AI " + parent.aiWins);

        StringBuilder sb = new StringBuilder();
        for (String s : parent.matchHistory) {
            sb.append(s).append("\n");
        }
        historyArea.setText(sb.toString());
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(0, 90, 160));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("BATTLESHIP COMMAND", 200, 150);

        g.setColor(Color.GRAY);
        g.fillRect(shipX, 300, 120, 20);
        g.fillRect(shipX + 40, 280, 40, 20);
    }

    public void actionPerformed(ActionEvent e) {
        shipX += 2;
        if (shipX > getWidth()) shipX = -120;
        repaint();
    }
}



class GamePanel extends JPanel {

    static final int SIZE = 10;

    CellButton[][] grid = new CellButton[SIZE][SIZE];

    Board playerBoard = new Board();
    Board aiBoard = new Board();

    boolean placing = true;
    boolean horizontal = true;

    int currentShip = 0;
    int turnCount = 0;

    JLabel status = new JLabel("Place ships");
    JButton rotate = new JButton("Rotate");
    JButton confirm = new JButton("Confirm");
    JButton undo = new JButton("Undo");

    BattleshipComplete parent;

    Ship[] ships = {
            new Ship("Carrier", 5),
            new Ship("Battleship", 4),
            new Ship("Cruiser", 3),
            new Ship("Submarine", 3),
            new Ship("Destroyer", 2)
    };

    SmartAI ai = new SmartAI();

    int previewRow = -1;
    int previewCol = -1;

    public GamePanel(BattleshipComplete parent) {
        this.parent = parent;

        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                CellButton btn = new CellButton(r, c);
                grid[r][c] = btn;

                btn.addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        if (placing) showPreview(btn.row, btn.col);
                    }
                });

                btn.addActionListener(e -> handleClick(btn.row, btn.col));
                gridPanel.add(btn);
            }
        }

        JPanel top = new JPanel();
        top.add(rotate);
        top.add(confirm);
        top.add(undo);
        top.add(status);

        rotate.addActionListener(e -> horizontal = !horizontal);
        confirm.addActionListener(e -> placeShip());
        undo.addActionListener(e -> undoShip());

        add(top, BorderLayout.NORTH);
        add(gridPanel, BorderLayout.CENTER);

        aiBoard.randomPlaceShips(ships);
    }

    private void showPreview(int r, int c) {
        clearHighlights();

        previewRow = r;
        previewCol = c;

        Ship s = ships[currentShip];

        for (int i = 0; i < s.size; i++) {
            int rr = horizontal ? r : r + i;
            int cc = horizontal ? c + i : c;

            if (rr < SIZE && cc < SIZE && playerBoard.grid[rr][cc] == 0) {
                grid[rr][cc].setBackground(Color.YELLOW);
            }
        }
    }

    private void clearHighlights() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (playerBoard.grid[r][c] == 0) {
                    grid[r][c].setBackground(null);
                }
            }
        }
    }

    private void placeShip() {
        if (previewRow == -1) return;

        Ship s = ships[currentShip];

        if (playerBoard.placeShip(s, previewRow, previewCol, horizontal)) {
            currentShip++;
            drawBoard();

            if (currentShip >= ships.length) {
                placing = false;
                status.setText("Battle started");
            } else {
                status.setText("Place: " + ships[currentShip].name);
            }
        }
        clearHighlights();
    }

    private void undoShip() {
        if (currentShip == 0) return;

        currentShip--;
        playerBoard.removeLastShip();
        drawBoard();
    }

    private void handleClick(int r, int c) {
        if (placing) return;

        turnCount++;

        int result = aiBoard.fire(r, c);

        if (result == 1) grid[r][c].setBackground(Color.RED);
        if (result == 0) grid[r][c].setBackground(Color.BLUE);

        if (aiBoard.allShipsSunk()) {
            parent.endGame(true, turnCount);
            return;
        }

        Timer t = new Timer(250, e -> aiMove());
        t.setRepeats(false);
        t.start();
    }

    private void aiMove() {
        Point p = ai.nextMove(playerBoard);
        playerBoard.fire(p.x, p.y);

        if (playerBoard.allShipsSunk()) {
            parent.endGame(false, turnCount);
        }
    }

    private void drawBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (playerBoard.grid[r][c] == 1) {
                    grid[r][c].setBackground(Color.GRAY);
                } else {
                    grid[r][c].setBackground(null);
                }
            }
        }
    }
}



class SmartAI {

    Random rand = new Random();
    Queue<Point> targets = new LinkedList<>();

    public Point nextMove(Board board) {

        if (!targets.isEmpty()) {
            return targets.poll();
        }

        int r, c;
        do {
            r = rand.nextInt(10);
            c = rand.nextInt(10);
        } while (board.grid[r][c] == 2 || board.grid[r][c] == -1);

        if (board.grid[r][c] == 1) {
            targets.add(new Point(r + 1, c));
            targets.add(new Point(r - 1, c));
            targets.add(new Point(r, c + 1));
            targets.add(new Point(r, c - 1));
        }

        return new Point(r, c);
    }
}



class Board {
    int[][] grid = new int[10][10];
    Stack<java.util.List<Point>> placedShips = new Stack<>();

    public boolean placeShip(Ship ship, int r, int c, boolean horizontal) {
        java.util.List<Point> cells = new ArrayList<>();

        if (horizontal) {
            if (c + ship.size > 10) return false;
            for (int i = 0; i < ship.size; i++)
                if (grid[r][c + i] != 0) return false;
            for (int i = 0; i < ship.size; i++) {
                grid[r][c + i] = 1;
                cells.add(new Point(r, c + i));
            }
        } else {
            if (r + ship.size > 10) return false;
            for (int i = 0; i < ship.size; i++)
                if (grid[r + i][c] != 0) return false;
            for (int i = 0; i < ship.size; i++) {
                grid[r + i][c] = 1;
                cells.add(new Point(r + i, c));
            }
        }

        placedShips.push(cells);
        return true;
    }

    public void removeLastShip() {
        if (placedShips.isEmpty()) return;
        java.util.List<Point> cells = placedShips.pop();
        for (Point p : cells) grid[p.x][p.y] = 0;
    }

    public void randomPlaceShips(Ship[] ships) {
        Random rand = new Random();
        for (Ship s : ships) {
            while (true) {
                int r = rand.nextInt(10);
                int c = rand.nextInt(10);
                boolean h = rand.nextBoolean();
                if (placeShip(s, r, c, h)) break;
            }
        }
    }

    public int fire(int r, int c) {
        if (grid[r][c] == 1) {
            grid[r][c] = 2;
            return 1;
        }
        if (grid[r][c] == 0) {
            grid[r][c] = -1;
            return 0;
        }
        return -1;
    }

    public boolean allShipsSunk() {
        for (int[] row : grid)
            for (int cell : row)
                if (cell == 1) return false;
        return true;
    }
}



class CellButton extends JButton {
    int row, col;

    public CellButton(int r, int c) {
        row = r;
        col = c;
    }
}

class Ship {
    String name;
    int size;

    public Ship(String n, int s) {
        name = n;
        size = s;
    }
}
