package Variant1;

import java.time.LocalTime;
import java.util.ArrayList;

public class Variant1 extends Thread {
    private final int id;
    private final int y;

    public Variant1(int id, int y){
        System.out.println("Created Thread number " + id);
        this.id = id;
        this.y = y;
    }

    @Override
    public void run(){
        long startTime = System.nanoTime();

        searchForPrimeNumbers();

        long endTime = System.nanoTime();
        long elapsedTimeNs = endTime - startTime;
        double elapsedMs = elapsedTimeNs / 1_000_000.0;
        System.out.printf("\u001B[33mThread %d took: %.2f ms%n" + "\u001B[0m", id, elapsedMs);
    }

    private boolean isPrime(int n){
        boolean isPrime = n > 1;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
//        Print each prime as they're found in real time
        if (isPrime) {
            System.out.println("Thread ID[" + id + "] found a prime number: " + n + " at " + LocalTime.now());
        }

        return isPrime;
    }

    public ArrayList<Integer> searchForPrimeNumbers(){
        ArrayList<Integer> primes = new ArrayList<>();

        for(int i = 1; i <= y; i++){
            if(isPrime(i))
                primes.add(i);
        }

        return primes;
    }

}
