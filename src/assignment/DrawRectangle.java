/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.util.Scanner;

public class DrawRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the height of the rectangle: ");
        int height = sc.nextInt();

        System.out.print("Enter the width of the rectangle: ");
        int width = sc.nextInt();

        // Vẽ hình chữ nhật
        for (int i = 0; i < height; i++) {         
            for (int j = 0; j < width; j++) {      
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
