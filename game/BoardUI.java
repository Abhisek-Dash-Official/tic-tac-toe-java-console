package game;

import java.awt.*;
import java.awt.event.*;

public class BoardUI {

    private Frame frame;
    private Button[][] buttons = new Button[3][3];
    private Label status;

    private int clicked = -1;

    public BoardUI() {

        frame = new Frame("Tic Tac Toe");
        frame.setSize(420, 480);
        frame.setLayout(new BorderLayout());
        frame.setBackground(new Color(18, 18, 18));

        // top status text
        status = new Label("Welcome to Tic Tac Toe", Label.CENTER);
        status.setFont(new Font("Segoe UI", Font.BOLD, 16));
        status.setForeground(Color.WHITE);
        status.setBackground(new Color(18, 18, 18));

        frame.add(status, BorderLayout.NORTH);

        Panel boardPanel = new Panel();
        boardPanel.setLayout(new GridLayout(3, 3, 8, 8));
        boardPanel.setBackground(new Color(18, 18, 18));

        Font font = new Font("Segoe UI", Font.BOLD, 42);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                Button btn = new Button("");
                btn.setFont(font);

                btn.setBackground(new Color(35, 35, 35));
                btn.setForeground(Color.WHITE);

                int pos = i * 3 + j + 1;

                btn.addActionListener(e -> clicked = pos);

                // hover zoom
                btn.addMouseListener(new MouseAdapter() {

                    public void mouseEntered(MouseEvent e) {
                        btn.setBackground(new Color(55, 55, 55));
                        btn.setFont(new Font("Segoe UI", Font.BOLD, 46));
                    }

                    public void mouseExited(MouseEvent e) {
                        btn.setBackground(new Color(35, 35, 35));
                        btn.setFont(font);
                    }
                });

                buttons[i][j] = btn;
                boardPanel.add(btn);
            }
        }

        frame.add(boardPanel, BorderLayout.CENTER);

        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
    }

    public void setStatus(String text) {
        status.setText(text);
    }

    public void update(char[][] board) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {
                    buttons[i][j].setLabel("");
                } else {
                    buttons[i][j].setLabel(String.valueOf(board[i][j]));

                    if (board[i][j] == 'X') {
                        buttons[i][j].setForeground(new Color(255, 70, 70));
                    } else {
                        buttons[i][j].setForeground(new Color(80, 160, 255));
                    }
                }
            }
        }
    }

    public int waitForClick() {

        clicked = -1;

        while (clicked == -1) {
            try {
                Thread.sleep(50);
            } catch (Exception e) {
            }
        }

        return clicked;
    }

    public void close() {
        frame.dispose();
    }
}