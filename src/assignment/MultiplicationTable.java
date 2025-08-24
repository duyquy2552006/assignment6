/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer from 2 to 9: ");
        int n = sc.nextInt();

        if (n < 2 || n > 9) {
            System.out.println("Invalid input! Please enter a number from 2 to 9.");
        } else {
         
            System.out.println("Multiplication Table of " + n + ":");
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }

        sc.close();
    }
}
