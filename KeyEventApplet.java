package mahadev; // Added this to match your error log path

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyEventApplet extends JFrame implements KeyListener {
    private JLabel label;

    public KeyEventApplet() {
        // Window setup
        setTitle("Key Event Demo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        label = new JLabel("Press any key...");
        label.setFont(new Font("Arial", Font.BOLD, 16));
        add(label);

        // Input setup
        addKeyListener(this);
        setFocusable(true);
        
        setVisible(true);
        requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        label.setText("Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    @Override
    public void keyReleased(KeyEvent e) {
        label.setText("Key Released: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // keyTyped is generally for character input; we'll leave it empty 
        // to avoid overwriting the 'Pressed' text immediately.
    }

    public static void main(String[] args) {
        // Standard way to launch Swing GUI
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new KeyEventApplet();
            }
        });
    }
}