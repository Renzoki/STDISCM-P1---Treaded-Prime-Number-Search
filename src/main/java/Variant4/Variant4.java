package Variant4;

import java.util.List;

public class Variant4 extends Thread {
    private final int id;
    private final int number;
    private double elapsedTimeMs;
    private final List<Integer> primeNumbers; // shared, synchronized list

    public Variant4(int id, int number, List<Integer> primeNumbers){
        this.id = id;
        this.number = number;
        this.primeNumbers = primeNumbers;
    }

    @Override
    public void run(){
        long startTime = System.nanoTime();

        if (isPrime(number)) {
            primeNumbers.add(number);
        }

        long endTime = System.nanoTime();
        long elapsedTimeNs = endTime - startTime;
        this.elapsedTimeMs = elapsedTimeNs / 1_000_000.0;
    }

    public void printElapsedTime(){
        System.out.printf("Thread %d took: %.4f ms%n", id, elapsedTimeMs);
    }

    private boolean isPrime(int n){
        if (n <= 1) return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}