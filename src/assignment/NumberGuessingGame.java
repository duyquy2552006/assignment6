/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secretNumber = rand.nextInt(100) + 1; // [1, 100]
        int guess = 0;

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("I have chosen a number between 1 and 100. Try to guess it!");

        while (guess != secretNumber) {
            System.out.print("Your guess: ");
            guess = sc.nextInt();

            if (guess > secretNumber) {
                System.out.println("Your number is higher than the secret number.");
            } else if (guess < secretNumber) {
                System.out.println("Your number is lower than the secret number.");
            } else {
                System.out.println("🎉 Congratulations! You guessed the secret number: " + secretNumber);
            }
        }

        sc.close();
    }
}
