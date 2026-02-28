/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perulangan;

import java.util.Scanner;

/*
oleh:
2405963 Aura Putri Kireina
 */

public class soalTiga {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.println("input n: ");
        int n = in.nextInt();
        
        int hasil = 1;
        if (n < 0) {
            System.out.println("n harus lebih dari 0");
        } else {
            System.out.print(n+"!=");
            for (int i = n; i >= 1; i--) {
                hasil *= i;
                if (i == 1) {
                    System.out.print(i);
                } else {
                    System.out.print(i+"*");
                }
            }
            System.out.print("="+hasil);
        }
    }
}
