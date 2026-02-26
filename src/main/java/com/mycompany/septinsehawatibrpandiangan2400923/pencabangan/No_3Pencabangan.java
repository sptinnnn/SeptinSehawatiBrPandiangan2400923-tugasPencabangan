package com.mycompany.septinsehawatibrpandiangan2400923.pencabangan;

import java.util.Scanner;

public class No_3Pencabangan {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan Jam Masuk (1-12): ");
            int jamMasuk = input.nextInt();
            
            System.out.print("Masukkan Jam Keluar (1-12): ");
            int jamKeluar = input.nextInt();
            
            int lamaKerja;
            
            if (jamKeluar > jamMasuk) {
                lamaKerja = jamKeluar - jamMasuk;
            } else {
                lamaKerja = (12 - jamMasuk) + jamKeluar;
            }
            
            System.out.println("Lama Bekerja: " + lamaKerja + " Jam");
        }
    }
}
