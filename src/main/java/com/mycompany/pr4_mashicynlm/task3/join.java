/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_mashicynlm.task3;



import java.util.Scanner;

public class join {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите задержку для Потока 1 (мс): ");
        long delay1 = scanner.nextLong();

        System.out.print("Введите задержку для Потока 2 (мс): ");
        long delay2 = scanner.nextLong();

        System.out.print("Введите задержку для Потока 3 (мс): ");
        long delay3 = scanner.nextLong();

        scanner.close();

        // Создаем потоки с заданными задержками
        Thread thread1 = new Thread(() -> {
            System.out.println("Поток 1 запущен.");
            try {
                Thread.sleep(delay1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Поток 1 прерван.");
            }
            System.out.println("Поток 1 завершен.");
        }, "Поток 1");

        Thread thread2 = new Thread(() -> {
            System.out.println("Поток 2 запущен.");
            try {
                Thread.sleep(delay2);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Поток 2 прерван.");
            }
            System.out.println("Поток 2 завершен.");
        }, "Поток 2");

        Thread thread3 = new Thread(() -> {
            System.out.println("Поток 3 запущен.");
            try {
                Thread.sleep(delay3);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Поток 3 прерван.");
            }
            System.out.println("Поток 3 завершен.");
        }, "Поток 3");

        // Запускаем потоки
        thread1.start();
        thread2.start();
        thread3.start();

        // Ожидаем завершения всех потоков
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Основной поток был прерван во время ожидания.");
        }

        System.out.println("✅ Все потоки завершены. Основной поток продолжает работу.");
    }
}