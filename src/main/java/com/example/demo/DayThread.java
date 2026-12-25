package com.example.demo;

class DayThread extends Thread {

    private Printer printer;

    public DayThread(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {

        String[] days = {
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday"
        };

        for (String day : days) {
            printer.printDays(day);
        }
    }
}