/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum2;

import java.util.Scanner;

/**
 *
 * @author nuwfa
 */
public class Mainpersegi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("-- MENU --");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang");
            System.out.println("3. Keluar");
            System.out.print("Pilih : ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi : ");
                    int sisi = sc.nextInt();
                    Persegi persegi = new Persegi(sisi, 0);
                    System.out.println("Sisi : " + sisi);
                    System.out.println("Luas : " + persegi.getLuas(sisi));
                    System.out.println("Keliling : " + persegi.getKeliling(sisi));
                    break;
                case 2:
                    System.out.print("Masukkan panjang : ");
                    int panjang = sc.nextInt();
                    System.out.print("Masukkan lebar : ");
                    int lebar = sc.nextInt();
                    Persegi persegipanjang = new Persegi(panjang, lebar);
                    System.out.println("Panjang : " + panjang);
                    System.out.println("Lebar : " + lebar);
                    System.out.println("Luas : " + persegipanjang.getLuas());
                    System.out.println("Keliling : " + persegipanjang.getKeliling());
                    break;
                case 3:
                    System.out.println("Terima kasih");
                    return;
                default:
                    System.out.println("Pilihan salah");
                    break;
            }
        } while (pilihan != 3);

        sc.close();
    }
} 

