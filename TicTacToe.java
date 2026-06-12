import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {
    private JButton[] buttons = new JButton[9];
    private char currentPlayer = 'X';
    private boolean gameActive = true;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setLayout(new GridLayout(3, 3));
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.PLAIN, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].setBackground(Color.WHITE);
            buttons[i].setForeground(Color.BLACK);
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton buttonClicked = (JButton) e.getSource();

        if (!gameActive || !buttonClicked.getText().equals("")) {
            return;
        }

        buttonClicked.setText(String.valueOf(currentPlayer));

        if (checkWin()) {
            JOptionPane.showMessageDialog(this, currentPlayer + " Wins!");
            gameActive = false;
        } else if (checkDraw()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            gameActive = false;
        } else {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private boolean checkWin() {
        int[][] winPatterns = {
                { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
                { 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
                { 0, 4, 8 }, { 2, 4, 6 }
        };

        for (int[] pattern : winPatterns) {
            if (buttons[pattern[0]].getText().equals(String.valueOf(currentPlayer)) &&
                    buttons[pattern[1]].getText().equals(String.valueOf(currentPlayer)) &&
                    buttons[pattern[2]].getText().equals(String.valueOf(currentPlayer))) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDraw() {
        for (JButton button : buttons) {
            if (button.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    public void resetGame() {
        for (JButton button : buttons) {
            button.setText("");
        }
        currentPlayer = 'X';
        gameActive = true;
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();

        int option = JOptionPane.showConfirmDialog(game, "Do you want to play again?", "Game Over",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            game.resetGame();
        } else {
            System.exit(0);
        }
    }
}
