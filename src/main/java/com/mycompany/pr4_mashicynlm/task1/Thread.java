/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_mashicynlm.task1;


public class Thread extends java.lang.Thread {

    private final String threadName;

    public Thread(String name) {
        super(name); // Устанавливаем имя потока
        this.threadName = name;
    }

    @Override
    public void run() {
        System.out.println("Поток " + threadName + " начал выполнение.");
        try {
            // Имитация работы
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(threadName + " был прерван.");
        }
        System.out.println("Поток " + threadName + " завершил выполнение.");
    }

    public static void main(String[] args) {
        // Создаем и запускаем 3 потока
        Thread thread1 = new Thread("Первый поток");
        Thread thread2 = new Thread("Второй поток");
        Thread thread3 = new Thread("Третий поток");

        thread1.start();
        thread2.start();
        thread3.start();

        System.out.println("Основной поток продолжает выполнение.");
    }
}