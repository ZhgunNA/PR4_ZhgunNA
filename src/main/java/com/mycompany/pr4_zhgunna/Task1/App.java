/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_zhgunna.Task1;

/**
 *
 * @author ZhgunNA
 */
class MyThread1 extends Thread {

    @Override
    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

class MyThread2 extends Thread {

    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

class MyThread3 extends Thread {

    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Создание нового потока
        MyThread1 myThread1 = new MyThread1();
        // Запуск нового потока
        myThread1.start();
        System.out.println("Первый поток продолжает выполнение.");

        // Создание нового потока
        MyThread2 myThread2 = new MyThread2();
        // Запуск нового потока
        myThread2.start();
        System.out.println("Второй поток продолжает выполнение.");

        // Создание нового потока
        MyThread3 myThread3 = new MyThread3();
        // Запуск нового потока
        myThread3.start();
        System.out.println("Третий поток продолжает выполнение.");
    }

}
