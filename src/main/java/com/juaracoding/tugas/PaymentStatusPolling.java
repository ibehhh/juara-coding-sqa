package com.juaracoding.tugas;

public class PaymentStatusPolling {
    public static void main(String[] args) throws InterruptedException {
        String transactionId = "TRX-VA-202610-0981";
        int maxAttempts = 5;
        int currentAttempt = 0;
        String currentStatus = "PENDING";
        boolean isCompleted = false;

        System.out.println("Memulai Polling Transaksi: " + transactionId);
        System.out.println("Maksimal Percobaan: " + maxAttempts);
        System.out.println("--------------------------------------------------");

        while (currentAttempt < maxAttempts) {
            currentAttempt++;
            System.out.println("[Polling #" + currentAttempt + "] Memeriksa status transaksi.");

            // Simulasi perubahan status dari server backend:
            // Percobaan 1-2: PENDING, Percobaan 3: SETTLED
            if (currentAttempt == 3) {
                currentStatus = "SETTLED";
            }

            if (currentStatus.equals("SETTLED")) {
                System.out.println(" > Transaksi BERHASIL diselesaikan (SETTLED) pada percobaan ke-" + currentAttempt);
                isCompleted = true;
                break; // Keluar dari loop seketika
            } else {
                System.out.println(" Status saat ini: " + currentStatus + " > Menunggu 1 detik.");
                Thread.sleep(1000); // Simulasi jeda 1 detik
            }
        }

        System.out.println("--------------------------------------------------");
        if (isCompleted) {
            System.out.println("Hasil Verifikasi QA: [PASS] Pembayaran tervalidasi tepat waktu.");
        } else {
            System.out.println("Hasil Verifikasi QA: [FAIL] Timeout! Transaksi masih gantung.");
        }
    }
}
