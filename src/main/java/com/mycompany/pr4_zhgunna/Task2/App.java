/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_zhgunna.Task2;

/**
 *
 * @author Student 2
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        class MyRunnable1 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
                System.out.println("Первый поток пошёл");
            }
        }

        class MyRunnable2 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
                System.out.println("Второй поток пошёл");
            }
        }

        class MyRunnable3 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
                System.out.println("Третий поток пошёл");
            }
        }
        // Создание и запуск нового потока
        Thread thread = new Thread(new MyRunnable1());
        thread.start();

        // Создание и запуск нового потока
        Thread thread2 = new Thread(new MyRunnable2());
        thread2.start();

        // Создание и запуск нового потока
        Thread thread3 = new Thread(new MyRunnable3());
        thread3.start();
    }

}
