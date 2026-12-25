package com.example.demo;

public class NumberThread extends Thread {

    private Printer printer;

    public NumberThread(Printer printer) {
        this.printer = printer;
    }
    @Override
    public void run() {
    for(int i = 0; i < 5; i++) {
        printer.printNumber(i);
    }
    }
}
