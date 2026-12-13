-- ============================================================================
-- 02_seed_data_dml.sql
-- Core Banking Fraud & Audit Trail Database Testing - Seed Data (DML)
-- ============================================================================

-- 1. Seed Data Nasabah (Minimal 4 Data)
INSERT INTO customers (cif_number, full_name, email, phone_number, kyc_status) VALUES
('CIF-2026-001', 'Siti Aminah',       'siti.aminah@bankdigital.co.id',     '081234567801', 'VERIFIED'),
('CIF-2026-002', 'Budi Hermawan',     'budi.hermawan@bankdigital.co.id',   '081234567802', 'VERIFIED'),
('CIF-2026-003', 'Rina Amelia',       'rina.amelia@bankdigital.co.id',     '081234567803', 'VERIFIED'),
('CIF-2026-004', 'Dedi Kurniawan',    'dedi.kurniawan@bankdigital.co.id',  '081234567804', 'VERIFIED'),
('CIF-2026-005', 'Dewi Hermawan Putri','dewi.hermawan@bankdigital.co.id',  '081234567805', 'PENDING');

-- 2. Seed Data Rekening Tabungan (Minimal 4 Data dengan Variasi Saldo & Status)
INSERT INTO accounts (customer_id, account_number, account_type, balance, daily_limit, status) VALUES
(1, '8801000001', 'SAVINGS', 15500000.00, 25000000.00, 'ACTIVE'),
(2, '8801000002', 'SAVINGS',  8750000.00, 20000000.00, 'ACTIVE'),
(3, '8801000003', 'SAVINGS',  2500000.00, 10000000.00, 'ACTIVE'),
(4, '8801000004', 'SAVINGS', 45000000.00, 50000000.00, 'ACTIVE'),
(5, '8801000005', 'SAVINGS',   750000.00, 10000000.00, 'INACTIVE');

-- 3. Seed Data Riwayat Transaksi (Minimal 6 Data: Sukses, Over Limit, Saldo Kurang)
INSERT INTO transactions (reference_no, account_id, target_account, channel, transaction_type, amount, status, failure_reason, created_at) VALUES
('TRX-2026-0001', 1, 'BCA-9901827361',     'MOBILE_BANKING',   'TRANSFER',  2500000.00, 'SUCCESS', NULL,                           '2026-10-08 09:15:30'),
('TRX-2026-0002', 2, 'MANDIRI-1122334455', 'MOBILE_BANKING',   'TRANSFER', 12000000.00, 'SUCCESS', NULL,                           '2026-10-08 10:20:00'),
('TRX-2026-0003', 3, 'BRI-5566778899',     'MOBILE_BANKING',   'TRANSFER',  5000000.00, 'FAILED',  'INSUFFICIENT_BALANCE',         '2026-10-08 11:05:12'),
('TRX-2026-0004', 1, 'BNI-7788990011',     'INTERNET_BANKING', 'TRANSFER', 30000000.00, 'FAILED',  'EXCEEDS_DAILY_TRANSFER_LIMIT', '2026-10-08 13:45:00'),
('TRX-2026-0005', 4, 'BCA-4455667788',     'INTERNET_BANKING', 'TRANSFER', 22500000.00, 'SUCCESS', NULL,                           '2026-10-08 14:30:45'),
('TRX-2026-0006', 2, 'BRI-3344556677',     'ATM',              'TRANSFER',   500000.00, 'SUCCESS', NULL,                           '2026-10-08 16:10:00'),
('OLD-2025-0099', 5, 'BNI-1112223334',     'MOBILE_BANKING',   'TRANSFER',  1200000.00, 'FAILED',  'ACCOUNT_INACTIVE',             '2025-12-20 18:00:00');
