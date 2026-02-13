import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ChessGame extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChessGame());
    }

    CardLayout layout = new CardLayout();
    JPanel mainPanel = new JPanel(layout);

    public ChessGame() {
        setTitle("Online Chess Simulator");
        setSize(700, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel.add(new TitleScreen(), "title");
        add(mainPanel);

        setVisible(true);
    }

    class TitleScreen extends JPanel {
        public TitleScreen() {
            setLayout(new GridBagLayout());
            setBackground(Color.BLACK);

            JLabel title = new JLabel("ONLINE CHESS");
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Arial", Font.BOLD, 36));

            JButton single = new JButton("Singleplayer vs AI");
            JButton multi = new JButton("Local Multiplayer");

            single.addActionListener(e -> startGame(true));
            multi.addActionListener(e -> startGame(false));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridy = 0;
            add(title, gbc);

            gbc.gridy = 1;
            add(single, gbc);

            gbc.gridy = 2;
            add(multi, gbc);
        }

        void startGame(boolean ai) {
            GamePanel gp = new GamePanel(ai);
            mainPanel.add(gp, "game");
            layout.show(mainPanel, "game");
        }
    }

    class GamePanel extends JPanel {
        ChessBoard board;
        boolean vsAI;

        public GamePanel(boolean vsAI) {
            this.vsAI = vsAI;
            setLayout(new BorderLayout());
            board = new ChessBoard(vsAI);
            add(board, BorderLayout.CENTER);
        }
    }

    class ChessBoard extends JPanel implements MouseListener {
        Piece[][] board = new Piece[8][8];
        boolean whiteTurn = true;
        boolean vsAI;

        int selectedRow = -1;
        int selectedCol = -1;

        public ChessBoard(boolean vsAI) {
            this.vsAI = vsAI;
            setPreferredSize(new Dimension(640, 640));
            addMouseListener(this);
            setupBoard();
        }

        void setupBoard() {
            for (int i = 0; i < 8; i++) {
                board[1][i] = new Pawn(false);
                board[6][i] = new Pawn(true);
            }

            board[0][0] = new Rook(false);
            board[0][7] = new Rook(false);
            board[7][0] = new Rook(true);
            board[7][7] = new Rook(true);

            board[0][1] = new Knight(false);
            board[0][6] = new Knight(false);
            board[7][1] = new Knight(true);
            board[7][6] = new Knight(true);

            board[0][2] = new Bishop(false);
            board[0][5] = new Bishop(false);
            board[7][2] = new Bishop(true);
            board[7][5] = new Bishop(true);

            board[0][3] = new Queen(false);
            board[7][3] = new Queen(true);

            board[0][4] = new King(false);
            board[7][4] = new King(true);
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            int size = getWidth() / 8;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if ((r + c) % 2 == 0)
                        g.setColor(new Color(240, 217, 181));
                    else
                        g.setColor(new Color(181, 136, 99));

                    g.fillRect(c * size, r * size, size, size);

                    if (board[r][c] != null) {
                        board[r][c].draw(g, c * size, r * size, size);
                    }
                }
            }
        }

        public void mousePressed(MouseEvent e) {
            int size = getWidth() / 8;
            int col = e.getX() / size;
            int row = e.getY() / size;

            if (selectedRow == -1) {
                if (board[row][col] != null &&
                        board[row][col].white == whiteTurn) {
                    selectedRow = row;
                    selectedCol = col;
                }
            } else {
                movePiece(selectedRow, selectedCol, row, col);
                selectedRow = -1;
                selectedCol = -1;
            }

            repaint();
        }

        void movePiece(int r1, int c1, int r2, int c2) {
            Piece p = board[r1][c1];
            if (p == null) return;

            if (p.isValidMove(board, r1, c1, r2, c2)) {
                board[r2][c2] = p;
                board[r1][c1] = null;
                whiteTurn = !whiteTurn;

                if (vsAI && !whiteTurn) {
                    aiMove();
                }
            }
        }

        void aiMove() {
            java.util.List<Move> moves = new ArrayList<>();

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    Piece p = board[r][c];
                    if (p != null && !p.white) {
                        for (int r2 = 0; r2 < 8; r2++) {
                            for (int c2 = 0; c2 < 8; c2++) {
                                if (p.isValidMove(board, r, c, r2, c2)) {
                                    moves.add(new Move(r, c, r2, c2));
                                }
                            }
                        }
                    }
                }
            }

            if (!moves.isEmpty()) {
                Move m = moves.get(new Random().nextInt(moves.size()));
                board[m.r2][m.c2] = board[m.r1][m.c1];
                board[m.r1][m.c1] = null;
                whiteTurn = true;
            }
        }

        public void mouseReleased(MouseEvent e) {}
        public void mouseClicked(MouseEvent e) {}
        public void mouseEntered(MouseEvent e) {}
        public void mouseExited(MouseEvent e) {}
    }

    class Move {
        int r1, c1, r2, c2;
        Move(int a, int b, int c, int d) {
            r1 = a; c1 = b; r2 = c; c2 = d;
        }
    }

    abstract class Piece {
        boolean white;

        Piece(boolean white) {
            this.white = white;
        }

        abstract boolean isValidMove(Piece[][] board,
                                     int r1, int c1,
                                     int r2, int c2);

        void draw(Graphics g, int x, int y, int size) {
            g.setColor(white ? Color.WHITE : Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, size / 2));
            g.drawString(symbol(), x + size/3, y + size/2);
        }

        abstract String symbol();
    }

    class Pawn extends Piece {
        Pawn(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            int dir = white ? -1 : 1;
            if (c1 == c2 && b[r2][c2] == null) {
                if (r2 == r1 + dir) return true;
            }
            return false;
        }

        String symbol() { return "P"; }
    }

    class Rook extends Piece {
        Rook(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            return r1 == r2 || c1 == c2;
        }

        String symbol() { return "R"; }
    }

    class Knight extends Piece {
        Knight(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            int dr = Math.abs(r1 - r2);
            int dc = Math.abs(c1 - c2);
            return dr * dc == 2;
        }

        String symbol() { return "N"; }
    }

    class Bishop extends Piece {
        Bishop(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            return Math.abs(r1 - r2) == Math.abs(c1 - c2);
        }

        String symbol() { return "B"; }
    }

    class Queen extends Piece {
        Queen(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            return r1 == r2 || c1 == c2 ||
                   Math.abs(r1 - r2) == Math.abs(c1 - c2);
        }

        String symbol() { return "Q"; }
    }

    class King extends Piece {
        King(boolean w) { super(w); }

        boolean isValidMove(Piece[][] b, int r1, int c1, int r2, int c2) {
            return Math.abs(r1 - r2) <= 1 &&
                   Math.abs(c1 - c2) <= 1;
        }

        String symbol() { return "K"; }
    }
}
