CREATE SCHEMA IF NOT EXISTS bank;

CREATE TABLE IF NOT EXISTS transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    idempotency_key VARCHAR(64) NOT NULL UNIQUE,

    from_account_id BIGINT NOT NULL,
    to_account_id BIGINT NOT NULL,

    amount DECIMAL(14,2) NOT NULL CHECK (amount > 0),

    status ENUM('SUBMITTED', 'RUNNING', 'SUCCESS', 'FAILED') NOT NULL,

    -- external counterparty metadata (nullable)
    counterparty_name VARCHAR(255),
    counterparty_account_number VARCHAR(64),
    counterparty_bank_code VARCHAR(32),
    external_reference VARCHAR(128),

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_status (status),
    INDEX idx_from_account (from_account_id),
    INDEX idx_to_account (to_account_id),
    INDEX idx_created_at (created_at)
);