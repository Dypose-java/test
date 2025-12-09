package tests.threads;

import lombok.SneakyThrows;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    @SneakyThrows
    public static void main(String[] args) {
        MyThread myThread = new MyThread("name", 2);
        System.out.println("Старт main");
        for (int i = 0; i < 10; i++) {
            System.out.printf("Main поток %s\n",i);
        }
        myThread.join();
        myThread.start();
        System.out.println("Конец main");
    }

}

class MyThread extends Thread {
    private int second;

    public MyThread(String name, int second) {
        super(name);
        this.second = second;
    }

    @SneakyThrows
    @Override
    public void run() {
        System.out.println(String.format("начало потока %s", this.getState().name()));
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
            System.out.println(String.format("засыпаю на %s", second));
            Thread.sleep(this.second);
        }
        System.out.println("Конец цикла");
        System.out.println(this.getState());
    }

}
