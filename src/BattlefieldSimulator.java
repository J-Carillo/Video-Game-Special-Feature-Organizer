import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;

public class BattlefieldSimulator extends JPanel implements ActionListener, KeyListener {

    Timer timer = new Timer(20, this);

    // Player turret
    double turretAngle = 0;
    int turretX = 400;
    int turretY = 500;

    // Base health
    int baseHealth = 100;

    // Game state
    int level = 1;
    int spawnTimer = 0;
    boolean gameOver = false;

    ArrayList<Enemy> enemies = new ArrayList<>();
    ArrayList<Bullet> bullets = new ArrayList<>();

    public BattlefieldSimulator() {
        JFrame frame = new JFrame("Battlefield Command Simulator");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setVisible(true);
        frame.addKeyListener(this);

        timer.start();
    }

    public static void main(String[] args) {
        new BattlefieldSimulator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    private void updateGame() {
        spawnTimer++;

        // Spawn enemies
        if (spawnTimer > 80 - level * 15) {
            spawnEnemy();
            spawnTimer = 0;
        }

        
        Iterator<Enemy> enemyIter = enemies.iterator();
        while (enemyIter.hasNext()) {
            Enemy enemy = enemyIter.next();
            enemy.update();

            if (enemy.y > 520) {
                baseHealth -= enemy.damage;
                enemyIter.remove();
            }
        }

        
        Iterator<Bullet> bulletIter = bullets.iterator();
        while (bulletIter.hasNext()) {
            Bullet bullet = bulletIter.next();
            bullet.update();

            if (bullet.y < 0 || bullet.x < 0 || bullet.x > 800) {
                bulletIter.remove();
                continue;
            }

            // Collision detection
            for (Enemy enemy : enemies) {
                if (enemy.getBounds().intersects(bullet.getBounds())) {
                    enemy.health -= bullet.damage;
                    bulletIter.remove();
                    break;
                }
            }
        }

        enemies.removeIf(e -> e.health <= 0);

        if (baseHealth <= 0) {
            gameOver = true;
        }
    }

    private void spawnEnemy() {
        int type = (int)(Math.random() * level);

        if (type == 0) {
            enemies.add(new Enemy(50, 0, 1, 10, 10));
        } else if (type == 1) {
            enemies.add(new Enemy(200, 0, 1.5, 20, 15));
        } else {
            enemies.add(new Enemy(350, 0, 2.2, 35, 20));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

                                                       // Background
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, 800, 600);

                                                           // Base
        g.setColor(Color.GRAY);
        g.fillRect(300, 520, 200, 40);

                                                            // Turret
        g.setColor(Color.GREEN);
        int barrelX = (int)(turretX + 40 * Math.cos(turretAngle));
        int barrelY = (int)(turretY - 40 * Math.sin(turretAngle));
        g.drawLine(turretX, turretY, barrelX, barrelY);
        g.fillOval(turretX - 10, turretY - 10, 20, 20);

        // Enemies
        for (Enemy enemy : enemies) {
            enemy.draw(g);
        }

        // Bullets
        g.setColor(Color.YELLOW);
        for (Bullet bullet : bullets) {
            g.fillOval((int)bullet.x, (int)bullet.y, 5, 5);
        }

        
        g.setColor(Color.WHITE);
        g.drawString("Base Health: " + baseHealth, 10, 20);
        g.drawString("Level: " + level, 10, 40);

        if (gameOver) {
            g.drawString("Game Over - Press R to Restart", 300, 300);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            turretAngle -= 0.1;
        }
        if (key == KeyEvent.VK_RIGHT) {
            turretAngle += 0.1;
        }
        if (key == KeyEvent.VK_SPACE && !gameOver) {
            fireBullet();
        }
        if (key == KeyEvent.VK_R) {
            restart();
        }

        if (key == KeyEvent.VK_1) level = 1;
        if (key == KeyEvent.VK_2) level = 2;
        if (key == KeyEvent.VK_3) level = 3;
    }

    private void fireBullet() {
        double speed = 6;
        double vx = speed * Math.cos(turretAngle);
        double vy = -speed * Math.sin(turretAngle);

        bullets.add(new Bullet(turretX, turretY, vx, vy, 15));
    }

    private void restart() {
        enemies.clear();
        bullets.clear();
        baseHealth = 100;
        gameOver = false;
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    
    class Enemy {
        double x, y;
        double speed;
        int health;
        int damage;

        public Enemy(double x, double y, double speed, int health, int damage) {
            this.x = x;
            this.y = y;
            this.speed = speed;
            this.health = health;
            this.damage = damage;
        }

        void update() {
            y += speed;
        }

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillRect((int)x, (int)y, 20, 20);
        }

        Rectangle getBounds() {
            return new Rectangle((int)x, (int)y, 20, 20);
        }
    }

    
    class Bullet {
        double x, y;
        double vx, vy;
        int damage;

        public Bullet(double x, double y, double vx, double vy, int damage) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.damage = damage;
        }

        void update() {
            x += vx;
            y += vy;
        }

        Rectangle getBounds() {
            return new Rectangle((int)x, (int)y, 5, 5);
        }
    }
}
