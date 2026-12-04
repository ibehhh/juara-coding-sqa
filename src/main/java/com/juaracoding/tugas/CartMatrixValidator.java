package com.juaracoding.tugas;

import java.util.Locale;

public class CartMatrixValidator {
    public static void main(String[] args) {
        // 1. Dataset Item Belanja
        String[] namaBarang = {
            "Laptop Asus SDET",
            "Mechanical Keyboard",
            "Mouse Wireless",
            "USB-C Hub",
            "Monitor 24 Inch"
        };
        double[] hargaSatuan = {14_500_000, 850_000, 250_000, 350_000, 2_100_000};
        int[] kuantitasBeli = {1, 2, 2, 1, 1};
        boolean[] statusStok = {true, true, true, false, true};

        double totalBelanja = 0;
        double hargaTermahal = 0;
        String barangTermahal = "-";

        System.out.println("==========================================================");
        System.out.println("        E-COMMERCE CART & DISCOUNT MATRIX VALIDATOR       ");
        System.out.println("              JuaraCoding Bootcamp SQA 2026               ");
        System.out.println("==========================================================");
        System.out.println("RINCIAN ITEM KERANJANG:");

        // 2. Validasi Stok & Kalkulasi Subtotal per Item
        for (int i = 0; i < namaBarang.length; i++) {
            if (!statusStok[i]) {
                System.out.println("Warning: [" + namaBarang[i] + "] Stok Kosong!");
                continue;
            }

            double subtotal = hargaSatuan[i] * kuantitasBeli[i];
            totalBelanja += subtotal;

            if (hargaSatuan[i] > hargaTermahal) {
                hargaTermahal = hargaSatuan[i];
                barangTermahal = namaBarang[i];
            }

            System.out.println(
                "- " + namaBarang[i]
                + " | " + kuantitasBeli[i] + " x Rp " + String.format(Locale.US, "%,.2f", hargaSatuan[i])
                + " = Rp " + String.format(Locale.US, "%,.2f", subtotal)
            );
        }

        // 3. Kalkulasi Diskon Voucher
        double diskon = 0;
        String infoVoucher = "Tidak Ada Diskon";

        if (totalBelanja >= 10_000_000) {
            diskon = Math.min(totalBelanja * 0.10, 1_500_000);
            infoVoucher = "Voucher 10% (Maks. Rp 1,500,000.00)";
        } else if (totalBelanja >= 5_000_000) {
            diskon = totalBelanja * 0.05;
            infoVoucher = "Voucher 5%";
        }

        double totalBayarAkhir = totalBelanja - diskon;

        // 4. Cetak Struk Rincian Pengujian
        System.out.println("----------------------------------------------------------");
        System.out.println("Barang Paling Mahal  : " + barangTermahal + " (Rp " + String.format(Locale.US, "%,.2f", hargaTermahal) + ")");
        System.out.println("Total Belanja Bersih : Rp " + String.format(Locale.US, "%,.2f", totalBelanja));
        System.out.println("Promo Diterapkan     : " + infoVoucher);
        System.out.println("Potongan Diskon      : -Rp " + String.format(Locale.US, "%,.2f", diskon));
        System.out.println("----------------------------------------------------------");
        System.out.println("TOTAL BAYAR AKHIR    : Rp " + String.format(Locale.US, "%,.2f", totalBayarAkhir));
        System.out.println("==========================================================");
    }
}
