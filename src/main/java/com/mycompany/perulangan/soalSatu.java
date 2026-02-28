/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perulangan;

/*
oleh:
2405963 Aura Putri Kireina
 */
import java.util.Scanner;
public class soalSatu {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input n: ");
        int n = in.nextInt();
        
        if (n < 1) {
            System.out.println("n harus lebih dari 1");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.println(i);
            }
        }
    }
}
