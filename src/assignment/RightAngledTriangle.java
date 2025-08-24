/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Scanner;

public class RightAngledTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the height of the triangle: ");
        int h = sc.nextInt();

        // Vẽ tam giác vuông
        for (int i = 1; i <= h; i++) {           
            for (int j = 1; j <= i; j++) {       
                System.out.print(j);
            }
            System.out.println();
        }

        sc.close();
    }
}
