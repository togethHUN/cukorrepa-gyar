package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Készítő: Tóth Gergely, Szoft 1/N");
        System.out.println("Készítés dátuma: 2026-03-16");
        System.out.println("Cukorrépa gyár kocsit súlyai mázsában.");

        ArrayList<Double> adatok = Solution.inputData();
        
        Printer.printValues(adatok);

    }
}