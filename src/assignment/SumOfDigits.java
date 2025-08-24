/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input! Please enter a positive integer.");
        } else {
            int sum = 0;

            while (number > 0) {
                int digit = number % 10;  
                sum += digit;           
                number /= 10;            
            }

            System.out.println("The sum of the digits is: " + sum);
        }

        sc.close();
    }
}

