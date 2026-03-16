/*
* File: Solution.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-03-16
* Github: https://github.com/togethHUN
* Licenc: MIT
*/



package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    public static ArrayList<Double> inputData() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> masses = new ArrayList<>();
        
        System.out.println("Adja meg a mázsában az értékeket! (Végjel: bármilyen negatív szám)");

        while (true) {
            System.out.print("Súly: ");
            if (sc.hasNextDouble()) {
                double massValue = sc.nextDouble();
                if (massValue < 0) {
                    break;
                }
                masses.add(massValue);
            } else {
                sc.next(); 
                break;
            }
        }
        sc.close();

        return masses;
                 
    }
}

