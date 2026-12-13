-- ============================================================================
-- 03_qa_validation_queries.sql
-- Core Banking Fraud & Audit Trail Database Testing - QA Investigation Queries
-- ============================================================================

-- Query 1: Tampilkan seluruh rekening aktif dengan saldo antara Rp 1.000.000
--          dan Rp 20.000.000, diurutkan dari saldo tertinggi ke terendah.
SELECT
    account_id,
    customer_id,
    account_number,
    account_type,
    balance,
    status
FROM accounts
WHERE status = 'ACTIVE'
  AND balance BETWEEN 1000000 AND 20000000
ORDER BY balance DESC;

-- Query 2: Tampilkan transaksi melalui channel 'MOBILE_BANKING' dengan status 'SUCCESS'.
SELECT
    transaction_id,
    reference_no,
    account_id,
    target_account,
    channel,
    amount,
    status,
    created_at
FROM transactions
WHERE channel = 'MOBILE_BANKING'
  AND status = 'SUCCESS';

-- Query 3: Temukan nasabah yang namanya mengandung kata 'Aminah' atau 'Hermawan'
--          tanpa memperhatikan huruf besar/kecil (case-insensitive).
SELECT
    customer_id,
    cif_number,
    full_name,
    email,
    kyc_status
FROM customers
WHERE full_name ILIKE '%Aminah%'
   OR full_name ILIKE '%Hermawan%';

-- Query 4: Tampilkan 2 transaksi dengan nilai transfer terbesar.
SELECT
    transaction_id,
    reference_no,
    account_id,
    target_account,
    channel,
    amount,
    status
FROM transactions
ORDER BY amount DESC
LIMIT 2;

-- Query 5: Tampilkan transaksi gagal beserta alasannya yang nomor referensinya
--          diawali dengan 'TRX-2026'.
SELECT
    transaction_id,
    reference_no,
    account_id,
    channel,
    amount,
    status,
    failure_reason,
    created_at
FROM transactions
WHERE status = 'FAILED'
  AND reference_no LIKE 'TRX-2026%';
