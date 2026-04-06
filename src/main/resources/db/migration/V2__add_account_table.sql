CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    account_number VARCHAR(11) NOT NULL UNIQUE,

    type ENUM('INTERNAL', 'EXTERNAL') NOT NULL,

    -- cached balance (derived from ledger)
    balance DECIMAL(14,2) NOT NULL DEFAULT 0.00,

    currency CHAR(3) NOT NULL DEFAULT 'INR',

    status ENUM('ACTIVE', 'BLOCKED', 'CLOSED') NOT NULL DEFAULT 'ACTIVE',

    external_bank_code VARCHAR(8), -- for EXTERNAL accounts

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_type (type),
    INDEX idx_status (status)
);