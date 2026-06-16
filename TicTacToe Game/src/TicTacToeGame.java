// 6_TicTacToeGame.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeGame extends JFrame {
    private JButton[][] board = new JButton[3][3];
    private boolean xTurn = true;
    private int moves = 0;
    
    public TicTacToeGame() {
        setTitle("❌⭕ Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel gamePanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = new JButton("");
                board[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                board[i][j].addActionListener(new BoardListener(i, j));
                gamePanel.add(board[i][j]);
            }
        }
        
        JButton resetBtn = new JButton("🔄 New Game");
        resetBtn.addActionListener(e -> resetGame());
        
        add(gamePanel, BorderLayout.CENTER);
        add(resetBtn, BorderLayout.SOUTH);
        setVisible(true);
    }
    
    class BoardListener implements ActionListener {
        int row, col;
        public BoardListener(int r, int c) { row = r; col = c; }
        
        public void actionPerformed(ActionEvent e) {
            if (!board[row][col].getText().isEmpty()) return;
            
            board[row][col].setText(xTurn ? "X" : "O");
            board[row][col].setEnabled(false);
            
            if (checkWin()) {
                JOptionPane.showMessageDialog(null, (xTurn ? "X" : "O") + " Wins!");
                disableBoard();
                return;
            }
            
            if (++moves == 9) {
                JOptionPane.showMessageDialog(null, "Draw!");
                return;
            }
            
            xTurn = !xTurn;
        }
    }
    
    private boolean checkWin() {
        // Rows, Columns, Diagonals
        int[][] wins = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };
        
        for (int[] win : wins) {
            if (board[win[0]/3][win[0]%3].getText().equals(
                board[win[1]/3][win[1]%3].getText()) &&
                board[win[1]/3][win[1]%3].getText().equals(
                board[win[2]/3][win[2]%3].getText()) &&
                !board[win[0]/3][win[0]%3].getText().isEmpty()) return true;
        }
        return false;
    }
    
    private void disableBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j].setEnabled(false);
    }
    
    private void resetGame() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                board[i][j].setText("");
                board[i][j].setEnabled(true);
                board[i][j].setBackground(null);
            }
        xTurn = true;
        moves = 0;
    }
    
    public static void main(String[] args) { new TicTacToeGame(); }
}