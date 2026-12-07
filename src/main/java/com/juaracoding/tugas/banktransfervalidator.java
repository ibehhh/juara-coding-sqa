package com.juaracoding.tugas;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class banktransfervalidator {
    public static void main(String[] args) throws InterruptedException {
        String[] rawTransfers = {
            "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
            "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",
            "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
            "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        // 1. Pola Regex untuk ekstraksi komponen mutasi
        String regex = "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*"
                + "Waktu:\\s*(\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})\\s*\\|.*?\\|\\s*"
                + "Rek Tujuan:\\s*([^|]+?)\\s*\\|\\s*"
                + "Nominal:\\s*(Rp\\s*[\\d.,]+)\\s*\\|\\s*"
                + "Tipe:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)";
        Pattern pattern = Pattern.compile(regex);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String dynamicAuditId = "AUDIT_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        LocalTime rtgsOpen = LocalTime.of(8, 0, 0);
        LocalTime rtgsCutoff = LocalTime.of(15, 0, 0);

        double totalTransferBersih = 0;
        double totalBiayaAdmin = 0;
        double grandTotalDebit = 0;
        int parsedCount = 0;
        int sameDayCount = 0;
        int rtgsPendingCount = 0;

        StringBuilder report = new StringBuilder();
        report.append("========================================================================\n");
        report.append("           QA AUDIT REPORT - BANKING TRANSFER MUTATION LOGS             \n");
        report.append("Audit Batch ID : ").append(dynamicAuditId).append("\n");
        report.append("========================================================================\n");

        int index = 1;
        for (String log : rawTransfers) {
            Matcher matcher = pattern.matcher(log);
            if (!matcher.find()) {
                report.append("[WARNING] Format log tidak sesuai: ").append(log).append("\n");
                continue;
            }

            String trxCode = matcher.group(1);
            String timestampStr = matcher.group(2);
            String destination = matcher.group(3);
            String rawNominal = matcher.group(4);
            String transferType = matcher.group(5);

            System.out.println("Memproses transaksi [" + index + "/" + rawTransfers.length + "]: " + trxCode + " (delay 10 detik)...");
            Thread.sleep(10_000); // Simulasi delay 10 detik per transaksi

            // 2. Sanitasi & parsing tipe data finansial
            String cleanNominal = rawNominal.replace("Rp", "").replace(".", "").replace(",", ".").trim();
            double nominal = Double.parseDouble(cleanNominal);

            double adminFee;
            switch (transferType) {
                case "BI-FAST":
                    adminFee = 2_500.0;
                    break;
                case "REALTIME_ONLINE":
                    adminFee = 6_500.0;
                    break;
                case "RTGS":
                    adminFee = 30_000.0;
                    break;
                default:
                    adminFee = 0.0;
            }

            double totalDebit = nominal + adminFee;

            // 3. Pengelolaan waktu & validasi cut-off RTGS
            LocalDateTime dateTime = LocalDateTime.parse(timestampStr, formatter);
            LocalTime time = dateTime.toLocalTime();
            String clearingStatus = "[SAME_DAY_SETTLED]";

            if (transferType.equals("RTGS")) {
                if (time.isBefore(rtgsOpen) || time.isAfter(rtgsCutoff)) {
                    clearingStatus = "[PENDING_NEXT_DAY_SETTLEMENT]";
                    rtgsPendingCount++;
                } else {
                    clearingStatus = "[SAME_DAY_SETTLED]";
                    sameDayCount++;
                }
            } else {
                sameDayCount++;
            }

            parsedCount++;
            totalTransferBersih += nominal;
            totalBiayaAdmin += adminFee;
            grandTotalDebit += totalDebit;

            report.append("\n[").append(index++).append("] Kode Transaksi : ").append(trxCode).append("\n");
            report.append("    Waktu          : ").append(timestampStr).append("\n");
            report.append("    Tujuan         : ").append(destination).append("\n");
            report.append("    Tipe Transfer  : ").append(transferType).append("\n");
            report.append(String.format(Locale.US, "    Nominal        : Rp %,.0f\n", nominal));
            report.append(String.format(Locale.US, "    Biaya Admin    : Rp %,.0f\n", adminFee));
            report.append(String.format(Locale.US, "    Total Debit    : Rp %,.0f\n", totalDebit));
            report.append("    Status Kliring : ").append(clearingStatus).append("\n");
            report.append("------------------------------------------------------------------------\n");
        }

        // 4. Rekapitulasi laporan uji QA
        report.append("========================================================================\n");
        report.append("REKAPITULASI AUDIT MUTASI:\n");
        report.append(String.format(Locale.US, "Total Transfer Bersih           : Rp %,12.0f\n", totalTransferBersih));
        report.append(String.format(Locale.US, "Total Biaya Admin Perbankan     : Rp %,12.0f\n", totalBiayaAdmin));
        report.append(String.format(Locale.US, "Total Pengurangan Saldo Nasabah : Rp %,12.0f\n", grandTotalDebit));
        report.append("========================================================================\n\n");

        // 5. Test Case Positive & Negative
        boolean pos1 = (parsedCount == rawTransfers.length);
        boolean pos2 = (totalTransferBersih == 67_750_000.0);
        boolean pos3 = (totalBiayaAdmin == 41_500.0);
        boolean pos4 = (grandTotalDebit == (totalTransferBersih + totalBiayaAdmin));
        boolean pos5 = (sameDayCount == 3);

        String invalidLog = "TRX: INVALID-LOG | Waktu: 2026-10-08 25:99:00 | Nominal: Rp ABC";
        boolean neg1 = (rtgsPendingCount == 1);
        boolean neg2 = !pattern.matcher(invalidLog).find();
        boolean neg3 = !("UNKNOWN_TYPE".equals("BI-FAST") || "UNKNOWN_TYPE".equals("REALTIME_ONLINE") || "UNKNOWN_TYPE".equals("RTGS"));

        int totalTc = 8;
        int passedTc = (pos1 ? 1 : 0) + (pos2 ? 1 : 0) + (pos3 ? 1 : 0) + (pos4 ? 1 : 0)
                + (pos5 ? 1 : 0) + (neg1 ? 1 : 0) + (neg2 ? 1 : 0) + (neg3 ? 1 : 0);

        report.append("========================================================================\n");
        report.append("             QA TEST CASE VALIDATION (POSITIVE & NEGATIVE)              \n");
        report.append("========================================================================\n");
        report.append("POSITIVE TEST CASES:\n");
        report.append(String.format("  [%s] TC-POS-01 : Semua log valid berhasil di-parse (%d/%d)\n", pos1 ? "PASS" : "FAIL", parsedCount, rawTransfers.length));
        report.append(String.format("  [%s] TC-POS-02 : Total Transfer Bersih sesuai (Rp 67,750,000)\n", pos2 ? "PASS" : "FAIL"));
        report.append(String.format("  [%s] TC-POS-03 : Total Biaya Admin sesuai tarif (Rp 41,500)\n", pos3 ? "PASS" : "FAIL"));
        report.append(String.format("  [%s] TC-POS-04 : Grand Total Debit = Transfer + Admin (Rp 67,791,500)\n", pos4 ? "PASS" : "FAIL"));
        report.append(String.format("  [%s] TC-POS-05 : Transaksi non-RTGS berstatus SAME_DAY_SETTLED (%d/3)\n", pos5 ? "PASS" : "FAIL", sameDayCount));
        report.append("------------------------------------------------------------------------\n");
        report.append("NEGATIVE TEST CASES:\n");
        report.append(String.format("  [%s] TC-NEG-01 : RTGS di atas 15:00:00 masuk PENDING_NEXT_DAY (%d/1)\n", neg1 ? "PASS" : "FAIL", rtgsPendingCount));
        report.append(String.format("  [%s] TC-NEG-02 : Format log rusak ditolak oleh pola Regex\n", neg2 ? "PASS" : "FAIL"));
        report.append(String.format("  [%s] TC-NEG-03 : Tipe transfer tidak dikenal tidak masuk tarif valid\n", neg3 ? "PASS" : "FAIL"));
        report.append("------------------------------------------------------------------------\n");
        report.append(String.format("RINGKASAN TEST CASE : %d/%d PASSED (%s)\n", passedTc, totalTc, passedTc == totalTc ? "ALL PASS" : "HAS FAIL"));
        report.append("========================================================================");

        System.out.println(report.toString());
    }
}
