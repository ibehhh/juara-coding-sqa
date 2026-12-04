package com.juaracoding.tugas;

public class day3 {
    public static void main(String[] args) {
        String kata = "indonesia";
        int jumlahHuruf = kata.length();

        System.out.println("Jumlah huruf \"" + kata + "\": " + jumlahHuruf);

        for (int i = 1; i <= jumlahHuruf; i += 2) {
            System.out.println("Posisi #" + i + " : " + kata.charAt(i - 1));
        }
    }
}
