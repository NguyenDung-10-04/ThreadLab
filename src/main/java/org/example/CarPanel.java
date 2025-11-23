package org.example;

import javax.swing.JComponent;
import java.awt.*;

public class CarPanel extends JComponent {

    private Car car;
    private int x, y;
    private int delay;
    private CarQueue queue;
    private int direction;

    private int dx = 10;
    private int dy = 10;
    // constructor
    // xStart, yStart : initial position of the car
    // d: delay multiplier for speed
    // carQueue: use for directions
    // newCar: create a new object for drawing this panel
    public CarPanel(int xStart, int yStart, int d, CarQueue carQueue) {
        this.x = xStart;
        this.y = yStart;
        this.delay = d;
        this.queue = carQueue;
        this.car = new Car(x, y, this);
    }

    public void startAnimation() {
        Runnable r = () -> {
            try {
                while (true) {

                    direction = queue.deleteQueue();

                    switch (direction) {
                        case 0: y -= dy; break;  // up
                        case 1: y += dy; break;  // down
                        case 2: x += dx; break;  // right
                        case 3: x -= dx; break;  // left
                    }

                    // bounce back if hitting boundary
                    if (x < 0) x = 0;
                    if (x > 240) x = 240;   // 300 - car width (approx)
                    if (y < 0) y = 0;
                    if (y > 350) y = 350;   // 400 - height

                    repaint();
                    Thread.sleep(delay * 100);

                }
            } catch (InterruptedException e) {}
        };

        new Thread(r).start();
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        car.draw(g2, x, y);
    }
}
