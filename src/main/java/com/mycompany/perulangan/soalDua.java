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
public class soalDua {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("masukkan batas awal: ");
        int awal = in.nextInt();
        System.out.print("masukkan batas akhir: ");
        int akhir = in.nextInt();
        
        System.out.println("bilangan ganjil: ");
        int banyak = 0;
        for (int i = awal; i <= akhir; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
                banyak++;
            }
        }
        System.out.print("Banyaknya bilangan ganjil: " + banyak);
    }
}
