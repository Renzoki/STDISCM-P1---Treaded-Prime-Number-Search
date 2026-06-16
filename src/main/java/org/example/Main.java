package org.example;
import Variant1.Variant1;
import Variant2.Variant2;
import Variant3.Variant3;
import Variant4.Variant4;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        int[] config = getConfig();

        long startTime = System.nanoTime();

        System.out.println("Time started: " + LocalTime.now() + "\n------------------");
//        runVariant1(config);
//        runVariant2(config);
//        runVariant3(config);
//        runVariant4(config);
        long endTime = System.nanoTime();
        System.out.println("------------------\nTime finished:" + LocalTime.now());
        long elapsedTimeNs = endTime - startTime;
        double elapsedMs = elapsedTimeNs / 1_000_000.0;
        System.out.println("Total time elapsed: " + elapsedMs + "ms");
    }

    public static void runVariant1(int[] config){
        ArrayList<Variant1> threadList = new ArrayList<>();

        //Create threads
        for(int i = 1; i <= config[0]; i++){
            Variant1 v = new Variant1(i, config[1]);
            threadList.add(v);
        }

        //Run threads
        for (Variant1 v : threadList) {
            v.start();
        }

        //Make sure all threads are finished before final timestamp
        for (Variant1 v : threadList) {
            try {
                v.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void runVariant2(int[] config){
        ArrayList<Variant2> threadList = new ArrayList<>();

        //Create threads
        for(int i = 1; i <= config[0]; i++){
            Variant2 v = new Variant2(i, config[1]);
            threadList.add(v);
        }

        //Run threads
        for (Variant2 v : threadList) {
            v.start();
        }

        //Make sure all threads are finished before final timestamp
        for (Variant2 v : threadList) {
            try {
                v.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (Variant2 v : threadList) {
            v.printPrimeNumbers();
        }

        for (Variant2 v : threadList) {
            v.printElapsedTime();
        }
    }


    public static void runVariant3(int[] config){
        ArrayList<Variant3> threadList = new ArrayList<>();
        int x = config[0];
        int y = config[1];

        int quotient = y / x;
        int remainder = y % x;

        int start = 1;

        //Create threads
        for (int i = 0; i < x; i++) {
            int extra = i < remainder ? 1 : 0;
            int end = start + quotient + extra - 1;
            Variant3 v = new Variant3(i, start, end);
            threadList.add(v);
            start = end + 1;
        }

        //Run threads
        for (Variant3 v : threadList) {
            v.start();
        }

        //Make sure all threads are finished before final timestamp
        for (Variant3 v : threadList) {
            try {
                v.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (Variant3 v : threadList) {
            v.printPrimeNumbers();
        }

        for (Variant3 v : threadList) {
            v.printElapsedTime();
        }
    }

    public static void runVariant4(int[] config){
        int y = config[1];

        ArrayList<Variant4> threadList = new ArrayList<>();
        List<Integer> primeNumbers = Collections.synchronizedList(new ArrayList<>());

        // Create threads: one per number
        for (int i = 1; i <= y; i++) {
            Variant4 v = new Variant4(i, i, primeNumbers);
            threadList.add(v);
        }

        // Run threads
        for (Variant4 v : threadList) {
            v.start();
        }

        // Make sure all threads are finished before final timestamp
        for (Variant4 v : threadList) {
            try {
                v.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // Sort since thread completion order is not guaranteed
        Collections.sort(primeNumbers);

        System.out.println("======= PRIME NUMBERS (1 to " + y + ") =======");
        for (int p : primeNumbers) {
            System.out.println(p);
        }

        for (Variant4 v : threadList) {
            v.printElapsedTime();
        }
    }

    public static int[] getConfig(){
        File myObj = new File("src/main/resources/config.txt");
        int[] config = new int[2];

        try (Scanner myReader = new Scanner(myObj)) {
            for(int i = 0; i < 2; i++){
                config[i] = Integer.parseInt(myReader.nextLine());
                System.out.println((i == 0 ? "X" : "Y") + " = " + config[i]);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        }

        return config;
    }
}
