package mahadev;

import java.awt.*;
import java.awt.event.*;

public class MouseEventDemo extends Frame implements MouseListener {

    public MouseEventDemo() {
        // Frame properties
        setSize(400, 300);
        setTitle("AWT Mouse Event Example");
        setLayout(new FlowLayout());

        // Close logic
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // Adding MouseListener
        addMouseListener(this);
        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("Mouse Clicked at X:" + e.getX() + " Y:" + e.getY());
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("Mouse Entered the Frame");
        setBackground(Color.GREEN);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("Mouse Exited the Frame");
        setBackground(Color.WHITE);
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    public static void main(String[] args) {
        new MouseEventDemo();
    }
} // This final brace is often the one people miss!