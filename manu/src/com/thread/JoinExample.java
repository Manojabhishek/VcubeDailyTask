package com.thread;

class FirstThread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }
    }
}

class SecondThread extends Thread {

    @Override
    public void run() {
        for (int i = 50; i <= 100; i++) {
            System.out.println(i);
        }
    }
}

class ThirdThread extends Thread {

    @Override
    public void run() {
        for (int i = 100; i <= 150; i++) {
            System.out.println(i);
        }
    }
}

public class JoinExample {

    public static void main(String[] args)
            throws InterruptedException {

        FirstThread t1 = new FirstThread();
        SecondThread t2 = new SecondThread();
        ThirdThread t3 = new ThirdThread();

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        t3.join();
    }
}