package com.example.demo;

public class Printer {

    private int turn = 1;

    public synchronized void printNumber(int number) {
        try{
            while(turn!=1){
                wait();
            }
            System.out.println(number);
            turn=2;
            notifyAll();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public synchronized void printChar( char c) {
        try{
            while(turn!=2){
                wait();
            }
            System.out.println(c);
            turn=3;
            notifyAll();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public synchronized void printDays(String days) {
        try{
            while(turn!=3){
                wait();
            }
            System.out.println(days);
            turn=1;
            notifyAll();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
