package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        sharedQueue queue = new sharedQueue(1);

        List<Runnable> tasks = List.of(
                () -> System.out.println("Task 1: Processing payment"),
                () -> System.out.println("Task 2: Sending email receipt"),
                () -> System.out.println("Task 3: Updating inventory")
        );
        int id = 1;
        List<Thread> producers = new ArrayList<>();
        List<Thread> consumers = new ArrayList<>();
        for(Runnable task: tasks)
        {
            Thread th1 = new Thread(() -> {
                try {
                    queue.putItem(task);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }, "Producer " + id++);
            producers.add(th1);
        }

        id=1;
        for(Runnable task: tasks)
        {
            Thread th1 = new Thread(() -> {
                try {
                    queue.consumeItem();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }, "Consumer " + id++);
            consumers.add(th1);
        }

        for(Thread producer: producers)
        {
            producer.start();
        }
        for(Thread consumer: consumers)
        {
            consumer.start();
        }
        // Wait for all producers
        for (Thread producer : producers) {
            producer.join();
        }


        // Wait for all consumers
        for (Thread consumer : consumers) {
            consumer.join();
        }
        System.out.println("All tasks completed");

    }
}
