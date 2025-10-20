/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_mashicynlm.task2;


import java.util.concurrent.ThreadLocalRandom;

public class Runnable implements java.lang.Runnable {

    private final String data;

    public Runnable(String data) {
        this.data = data;
    }

    @Override
    public void run() {
        System.out.println("Выполняется поток с данными: " + data);
        try {
            // Рандомная задержка для наглядности
            int delay = ThreadLocalRandom.current().nextInt(1000, 3000);
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Поток с данными '" + data + "' был прерван.");
        }
        System.out.println("Завершено: " + data);
    }

    public static void main(String[] args) {
        // Создаем и запускаем 3 потока с разными данными
        Thread t1 = new Thread(new Runnable("Данные потока 1"));
        Thread t2 = new Thread(new Runnable("Данные потока 2"));
        Thread t3 = new Thread(new Runnable("Данные потока 3"));

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Основной поток продолжает выполнение.");
    }
}