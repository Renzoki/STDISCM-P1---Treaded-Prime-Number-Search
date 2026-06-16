package Variant3;

import java.util.ArrayList;

public class Variant3 extends Thread {
    private final int id;
    private final int x;
    private final int y;
    private double elapsedTimeMs;
    private ArrayList<Integer> primeNumbers;

    public Variant3(int id, int x, int y){
        System.out.println("Created Thread number " + id + " (Searching from  " + x + " to " + y + ")");
        this.id = id;
        this.x = x;
        this.y = y;
        this.primeNumbers = new ArrayList<>(y);
    }

    @Override
    public void run(){
        long startTime = System.nanoTime();

        searchForPrimeNumbers(x, y);

        long endTime = System.nanoTime();
        long elapsedTimeNs = endTime - startTime;
        double elapsedMs = elapsedTimeNs / 1_000_000.0;
        this.elapsedTimeMs = elapsedMs;
    }

    public void printPrimeNumbers(){
        System.out.println("======= THREAD [" + id + "] =======");
        for (int x : primeNumbers){
            System.out.println(x);
        }
    }

    public void printElapsedTime(){
        System.out.printf("\u001B[33mThread %d took: %.2f ms%n" + "\u001B[0m", id, elapsedTimeMs);
    }

    private boolean isPrime(int n){
        boolean isPrime = n > 1;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            primeNumbers.add(n);
        }

        return isPrime;
    }

    public ArrayList<Integer> searchForPrimeNumbers(int start, int finish){
        ArrayList<Integer> primes = new ArrayList<>();

        for(int i = start; i <= finish; i++){
            if(isPrime(i))
                primes.add(i);
        }

        return primes;
    }

}
