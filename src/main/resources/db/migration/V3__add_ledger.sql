CREATE TABLE IF NOT EXISTS ledger (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    transaction_id BIGINT NOT NULL,
    account_id BIGINT NOT NULL,

    amount DECIMAL(14,2) NOT NULL, -- +credit, -debit

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- prevent duplicate entries for same account in a transaction
    UNIQUE KEY uniq_tx_account (transaction_id, account_id),

    INDEX idx_account_time (account_id, created_at),
    INDEX idx_transaction (transaction_id),

    CONSTRAINT fk_ledger_transaction
        FOREIGN KEY (transaction_id) REFERENCES bank.transactions(id),

    CONSTRAINT fk_ledger_account
        FOREIGN KEY (account_id) REFERENCES bank.accounts(id)
);