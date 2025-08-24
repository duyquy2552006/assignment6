/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer N: ");
        int N = sc.nextInt();

        if (N < 0) {
            System.out.println("Invalid input! N must be non-negative.");
        } else {
            long factorial = 1;  // dùng long để tránh tràn số khi N lớn

            for (int i = N; i >= 1; i--) {
                factorial *= i;
            }

            System.out.println("The factorial of " + N + " is: " + factorial);
        }

        sc.close();
    }
}
