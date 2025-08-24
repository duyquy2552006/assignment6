/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Scanner;

public class AverageUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number;
        int sum = 0;
        int count = 0;

        System.out.println("Enter numbers (enter 0 to stop):");

        while (true) {
            System.out.print("Enter a number: ");
            number = sc.nextInt();

            if (number == 0) {
                break; // dừng khi nhập 0
            }

            sum += number;   
            count++;         
        }

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("The average is: " + average);
        } else {
            System.out.println("No numbers were entered.");
        }

        sc.close();
    }
}
