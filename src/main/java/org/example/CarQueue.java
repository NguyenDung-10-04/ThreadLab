package org.example;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Random;

public class CarQueue {

    private final Queue<Integer> queue; // store directions ( 0 = up/ 1 = down/ 2 = right/ 3 = left)
    private final Random random;

    // constructor
    public CarQueue() {
        queue = new ArrayDeque<>(); // empty
        random = new Random(); // new generator ranodm

        // preload with 6 directions
        for (int i = 0; i < 6; i++) {
            queue.add(random.nextInt(4));
        }
    }

    public synchronized int deleteQueue() {
        if (queue.isEmpty()) {
            return random.nextInt(4); // fallback
        }
        return queue.remove();
    }

    public void addToQueue() {
        Runnable r = () -> {
            try {
                while (true) {
                    synchronized (queue) {
                        queue.add(random.nextInt(4));
                    }
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {}
        };

        new Thread(r).start();
    }
}
