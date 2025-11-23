package org.example;

import javax.swing.*;

public class CarFrame {
    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setSize(300, 400);
        frame.setTitle("Cars");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        CarQueue queue = new CarQueue();

        CarPanel c1 = new CarPanel(0, 0, 1, queue);
        c1.setBounds(0,0,300,400);
        frame.add(c1);

        CarPanel c2 = new CarPanel(80, 100, 2, queue);
        c2.setBounds(0,0,300,400);
        frame.add(c2);

        CarPanel c3 = new CarPanel(30, 200, 3, queue);
        c3.setBounds(0,0,300,400);
        frame.add(c3);

        frame.setVisible(true);

        queue.addToQueue();
        c1.startAnimation();
        c2.startAnimation();
        c3.startAnimation();
    }
}
