-- ============================================================================
-- 01_schema_ddl.sql
-- Core Banking Fraud & Audit Trail Database Testing - DDL Schema
-- ============================================================================

DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS customers;

-- 1. Tabel Nasabah (customers)
CREATE TABLE customers (
    customer_id     SERIAL PRIMARY KEY,
    cif_number      VARCHAR(20) NOT NULL UNIQUE,
    full_name       VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    phone_number    VARCHAR(20) NOT NULL,
    kyc_status      VARCHAR(20) NOT NULL DEFAULT 'VERIFIED',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_kyc_status CHECK (kyc_status IN ('PENDING', 'VERIFIED', 'REJECTED'))
);

-- 2. Tabel Rekening Tabungan (accounts)
CREATE TABLE accounts (
    account_id      SERIAL PRIMARY KEY,
    customer_id     INT NOT NULL,
    account_number  VARCHAR(20) NOT NULL UNIQUE,
    account_type    VARCHAR(20) NOT NULL DEFAULT 'SAVINGS',
    balance         NUMERIC(18, 2) NOT NULL DEFAULT 0.00,
    daily_limit     NUMERIC(18, 2) NOT NULL DEFAULT 25000000.00,
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_accounts_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT chk_account_type CHECK (account_type IN ('SAVINGS', 'CHECKING', 'DEPOSIT')),
    CONSTRAINT chk_balance_non_negative CHECK (balance >= 0),
    CONSTRAINT chk_daily_limit_positive CHECK (daily_limit > 0),
    CONSTRAINT chk_account_status CHECK (status IN ('ACTIVE', 'INACTIVE', 'FROZEN', 'CLOSED'))
);

-- 3. Tabel Riwayat Transaksi (transactions)
CREATE TABLE transactions (
    transaction_id  SERIAL PRIMARY KEY,
    reference_no    VARCHAR(30) NOT NULL UNIQUE,
    account_id      INT NOT NULL,
    target_account  VARCHAR(30) NOT NULL,
    channel         VARCHAR(30) NOT NULL,
    transaction_type VARCHAR(20) NOT NULL DEFAULT 'TRANSFER',
    amount          NUMERIC(18, 2) NOT NULL,
    status          VARCHAR(20) NOT NULL,
    failure_reason  VARCHAR(150),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transactions_account FOREIGN KEY (account_id) REFERENCES accounts(account_id),
    CONSTRAINT chk_channel CHECK (channel IN ('MOBILE_BANKING', 'INTERNET_BANKING', 'ATM', 'TELLER')),
    CONSTRAINT chk_trx_type CHECK (transaction_type IN ('TRANSFER', 'PAYMENT', 'WITHDRAWAL', 'DEPOSIT')),
    CONSTRAINT chk_amount_positive CHECK (amount > 0),
    CONSTRAINT chk_trx_status CHECK (status IN ('SUCCESS', 'FAILED', 'PENDING'))
);
