package com.juaracoding.tugas;

import java.util.Locale;
import java.util.Scanner;

public class LoanCalculatorTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=================================================");
        System.out.println("FAST_DANA DIGITAL - QA LOAN DATA SIMULATOR");
        System.out.println("JuaraCoding Bootcamp SQA 2026");
        System.out.println("=================================================");

        // 1. Input Data Pengajuan Pinjaman
        System.out.print("1. Masukkan ID Pengajuan (misal: LOAN-2026-001) : ");
        String loanApplicationId = scanner.nextLine();

        System.out.print("2. Masukkan Nama Lengkap Nasabah                : ");
        String borrowerName = scanner.nextLine();

        System.out.print("3. Masukkan Pokok Pinjaman (IDR)                : ");
        double principalAmount = scanner.nextDouble();

        System.out.print("4. Masukkan Tenor Pinjaman (Bulan)              : ");
        int tenorMonths = scanner.nextInt();

        System.out.print("5. Masukkan Bunga Tahunan (%)                   : ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("6. Masukkan Biaya Provisi (%)                   : ");
        double provisionFeePercent = scanner.nextDouble();

        // 2. Kalkulasi Simulasi Pinjaman
        double provisionFeeAmount = principalAmount * (provisionFeePercent / 100.0);
        double netDisbursementAmount = principalAmount - provisionFeeAmount;
        double monthlyInterestRate = annualInterestRate / 12.0;
        double totalInterestAmount = principalAmount * (annualInterestRate / 100.0) * (tenorMonths / 12.0);
        double totalRepaymentAmount = principalAmount + totalInterestAmount;
        double monthlyInstallment = totalRepaymentAmount / tenorMonths;
        boolean isEligible = principalAmount >= 1_000_000.0 && principalAmount <= 50_000_000.0;

        // 3. Tampilkan Hasil Simulasi ke Console
        System.out.println("\n=================================================");
        System.out.println("FAST_DANA DIGITAL - QA LOAN DATA SIMULATOR");
        System.out.println("JuaraCoding Bootcamp SQA 2026");
        System.out.println("=================================================");
        System.out.println("ID Pengajuan        : " + loanApplicationId);
        System.out.println("Nama Nasabah        : " + borrowerName);
        System.out.println("Pokok Pinjaman      : Rp " + String.format(Locale.US, "%,.2f", principalAmount));
        System.out.println("Tenor               : " + tenorMonths + " Bulan");
        System.out.println("Biaya Provisi (" + provisionFeePercent + "%): Rp " + String.format(Locale.US, "%,.2f", provisionFeeAmount));
        System.out.println("Dana Diterima Cair  : Rp " + String.format(Locale.US, "%,.2f", netDisbursementAmount));
        System.out.println("-------------------------------------------------");
        System.out.println("Bunga Bulanan       : " + String.format(Locale.US, "%.2f", monthlyInterestRate) + "% / bulan");
        System.out.println("Total Bunga (" + annualInterestRate + "%): Rp " + String.format(Locale.US, "%,.2f", totalInterestAmount));
        System.out.println("Total Pengembalian  : Rp " + String.format(Locale.US, "%,.2f", totalRepaymentAmount));
        System.out.println("Cicilan per Bulan   : Rp " + String.format(Locale.US, "%,.2f", monthlyInstallment) + " / bulan");
        System.out.println("-------------------------------------------------");
        System.out.println("Status Approval     : " + (isEligible ? "ELIGIBLE [PASS]" : "NOT_ELIGIBLE [REJECTED]"));
        System.out.println("=================================================");

        scanner.close();
    }
}
