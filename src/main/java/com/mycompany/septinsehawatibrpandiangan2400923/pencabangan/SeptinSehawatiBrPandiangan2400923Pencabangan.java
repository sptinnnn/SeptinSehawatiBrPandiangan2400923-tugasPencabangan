package com.mycompany.septinsehawatibrpandiangan2400923.pencabangan;

import java.util.Scanner;

public class SeptinSehawatiBrPandiangan2400923Pencabangan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan huruf pertama (huruf kecil): ");
        char h1 = input.next().charAt(0);

        System.out.print("Masukkan huruf kedua (huruf kecil): ");
        char h2 = input.next().charAt(0);

        System.out.print("Masukkan huruf ketiga (huruf kecil): ");
        char h3 = input.next().charAt(0);

        if (!isVokal(h1) && isVokal(h2) && !isVokal(h3)) {
            System.out.println("Termasuk pola Konsonan-Vokal-Konsonan (KVK)");
        } else {
            System.out.println("Bukan pola Konsonan-Vokal-Konsonan (KVK)");
        }

        input.close();
    }

    public static boolean isVokal(char c) {
        return c == 'a' || c == 'i' || c == 'u' || c == 'e' || c == 'o';
    }
}