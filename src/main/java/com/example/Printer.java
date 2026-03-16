package com.example;
import java.util.ArrayList;

    
public class Printer {
    public static void printValues(ArrayList<Double> datas) {
        System.out.println("\n--- Mért mennyiségek ---");
        for (int i = 0; i < datas.size(); i++) {
            System.out.println((i + 1) + ". kocsi: " + datas.get(i) + " q");
        }
    }
}


