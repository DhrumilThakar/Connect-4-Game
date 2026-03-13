import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Connect4GUI {
    private JFrame frame;
    private JPanel boardPanel;
    private JButton[] columnButtons;
    private JLabel[][] cells;
    private char[][] board;
    private char currentPlayer;
    private int moveCount;

    public Connect4GUI() {
        frame = new JFrame("Connect 4");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLayout(new BorderLayout());

        
        board = new char[6][7];
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                board[row][col] = ' ';
            }
        }

        
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(6, 7));
        cells = new JLabel[6][7];

        columnButtons = new JButton[7];
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(1, 7));

        
        for (int i = 0; i < 7; i++) {
            final int col = i; 
            columnButtons[i] = new JButton("Drop in " + i);
            columnButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    makeMove(col);
                }
            });
            topPanel.add(columnButtons[i]);
        }

       
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                cells[row][col] = new JLabel(" ", SwingConstants.CENTER);
                cells[row][col].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                cells[row][col].setOpaque(true);
                cells[row][col].setBackground(Color.WHITE);
                boardPanel.add(cells[row][col]);
            }
        }

        
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(boardPanel, BorderLayout.CENTER);

        
        currentPlayer = 'R'; 
        moveCount = 0;

        frame.setVisible(true);
    }

   
    private void makeMove(int column) {
        if (!validate(column)) {
            JOptionPane.showMessageDialog(frame, "Column is full! Choose another.");
            return;
        }

       
        for (int row = 5; row >= 0; row--) {
            if (board[row][column] == ' ') {
                board[row][column] = currentPlayer;
                cells[row][column].setText(String.valueOf(currentPlayer));
                cells[row][column].setBackground(currentPlayer == 'R' ? Color.RED : Color.BLACK);
                moveCount++;
                break;
            }
        }

        if (isWinner(currentPlayer)) {
            JOptionPane.showMessageDialog(frame, currentPlayer == 'R' ? "Red Wins!" : "Black Wins!");
            resetGame();
        } else if (moveCount >= 42) {
            JOptionPane.showMessageDialog(frame, "It's a tie!");
            resetGame();
        } else {

            currentPlayer = (currentPlayer == 'R') ? 'B' : 'R';
        }
    }

    
    private boolean validate(int column) {
        return board[0][column] == ' ';
    }

    private boolean isWinner(char player) {
        
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player && board[row][col + 1] == player &&
                        board[row][col + 2] == player && board[row][col + 3] == player) {
                    return true;
                }
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 7; col++) {
                if (board[row][col] == player && board[row + 1][col] == player &&
                        board[row + 2][col] == player && board[row + 3][col] == player) {
                    return true;
                }
            }
        }

       
        for (int row = 3; row < 6; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == player && board[row - 1][col + 1] == player &&
                        board[row - 2][col + 2] == player && board[row - 3][col + 3] == player) {
                    return true;
                }
            }
        }

        for (int row = 3; row < 6; row++) {
            for (int col = 3; col < 7; col++) {
                if (board[row][col] == player && board[row - 1][col - 1] == player &&
                        board[row - 2][col - 2] == player && board[row - 3][col - 3] == player) {
                    return true;
                }
            }
        }

        return false;
    }

    
    private void resetGame() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                board[row][col] = ' ';
                cells[row][col].setText(" ");
                cells[row][col].setBackground(Color.WHITE);
            }
        }
        moveCount = 0;
        currentPlayer = 'R'; // Red starts again
    }

    public static void main(String[] args) {
        new Connect4GUI();
    }
}