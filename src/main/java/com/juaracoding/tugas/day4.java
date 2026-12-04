package com.juaracoding.tugas;

import java.util.Locale;

public class day4 {
    public static void main(String[] args) throws InterruptedException {
        // 1. Parsing ke int menggunakan Integer.parseInt()
        String txtPrice = "Rp. 1.500.000";
        String cleanInt = txtPrice.replace("Rp.", "").replace(".", "").trim();
        int priceInt = Integer.parseInt(cleanInt);
        double discount1 = priceInt * 0.05;
        double finalPrice1 = priceInt - discount1;

        System.out.println("=== 1. Integer.parseInt() ===");
        System.out.println("Harga Awal     : " + txtPrice);
        System.out.println("Tanpa Rp       : " + cleanInt);
        System.out.println("Discount (5%)  : Rp " + String.format(Locale.US, "%,.2f", discount1));
        System.out.println("Harga Akhir    : Rp " + String.format(Locale.US, "%,.2f", finalPrice1));

        System.out.println("\nMenunggu 1 detik sebelum perhitungan berikutnya...");
        Thread.sleep(10000); // Jeda 1 detik (1000 ms)

        System.out.println("\nMenunggu 1 detik sebelum perhitungan berikutnya...");
        Thread.sleep(1000); // Jeda 1 detik (1000 ms)

        // 2. Parsing ke double menggunakan Double.parseDouble() (format ada koma desimal)
        String txtPriceDecimal = "Rp 1.450.000,00";
        String cleanDouble = txtPriceDecimal.replace("Rp", "").replace(".", "").replace(",", ".").trim();
        double priceDouble = Double.parseDouble(cleanDouble);
        double discount2 = priceDouble * 0.05;
        double finalPrice2 = priceDouble - discount2;

        System.out.println("\n=== 2. Double.parseDouble() ===");
        System.out.println("Harga Awal     : " + txtPriceDecimal);
        System.out.println("Tanpa Rp       : " + cleanDouble);
        System.out.println("Discount (5%)  : Rp " + String.format(Locale.US, "%,.2f", discount2));
        System.out.println("Harga Akhir    : Rp " + String.format(Locale.US, "%,.2f", finalPrice2));
    }
}
