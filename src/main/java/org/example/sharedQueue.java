package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class sharedQueue {
    private final int capacity;
    private final Queue<Runnable> queue = new ArrayDeque<>();

    public sharedQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public void putItem(Runnable item) throws InterruptedException {
        synchronized (queue) {
            while (queue.size() == capacity) {
                queue.wait();
            }
            queue.add(item);
            queue.notifyAll();
        }
    }

    public void consumeItem() throws InterruptedException {
        Runnable item;
        synchronized (queue) {
            while (queue.isEmpty()) {
                queue.wait();
            }
            item = queue.remove();
            queue.notifyAll();
        }
        item.run();
    }
}
