package com.example.demo;

class AlphabetThread extends Thread {

    private Printer printer;

    public AlphabetThread(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {

        for (char c = 'A'; c <= 'E'; c++) {
            printer.printChar(c);
        }
    }
}