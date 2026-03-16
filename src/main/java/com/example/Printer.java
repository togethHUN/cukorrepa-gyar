/*
* File: Printer.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-03-16
* Github: https://github.com/togethHUN
* Licenc: MIT
*/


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


