package com.mycompany.septinsehawatibrpandiangan2400923.pencabangan;

import java.util.Scanner;

public class No_2Pencabangan {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan sisi pertama: ");
        int sisi1 = input.nextInt();
        
        System.out.print("Masukkan sisi kedua: ");
        int sisi2 = input.nextInt();
        
        System.out.print("Masukkan sisi ketiga: ");
        int sisi3 = input.nextInt();
        
        // Percabangan
        if (sisi1 == sisi2 && sisi2 == sisi3) {
            System.out.println("Termasuk Kubus");
        } else {
            System.out.println("Bukan Kubus");
        }
        
        input.close();
    }
}