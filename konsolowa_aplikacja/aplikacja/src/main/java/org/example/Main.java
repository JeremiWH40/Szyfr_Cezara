package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char Letter = 97;

        System.out.println("Podaj tekst: ");
        String text_no_coded = scanner.nextLine();

        System.out.println("Podaj klucz: ");
        int key = scanner.nextInt();

        StringBuilder text_coeded = new StringBuilder(text_no_coded);

        System.out.println("k = " + key);
        for (int i = 0; i < text_no_coded.length(); i++) {
            Letter = text_no_coded.charAt(i);
            if (Letter >= 120){
                Letter -= 23;
                text_coeded.setCharAt(i, Letter);
            } else if (Letter == 32) {
                text_coeded.setCharAt(i, Letter);
            } else if (Letter <= 97) {
                Letter += 23;
                text_coeded.setCharAt(i, Letter);
            } else {
                Letter += key;
                text_coeded.setCharAt(i, Letter);
            }
        }

        System.out.println("Teks zaszyfrowany: ");
        System.out.println(text_coeded);
    }

}