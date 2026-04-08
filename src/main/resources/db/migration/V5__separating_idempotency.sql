-- Create idempotency table
CREATE TABLE if NOT EXISTS idempotency_keys (
    idempotency_key binary(16) NOT NULL PRIMARY KEY,
    transaction_id BIGINT UNIQUE,
    status VARCHAR(50) NOT NULL,
    expires_at TIMESTAMP NOT NULL DEFAULT (CURRENT_TIMESTAMP + INTERVAL 24 HOUR),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_transaction
        FOREIGN KEY (transaction_id)
        REFERENCES transactions(id)
        ON DELETE CASCADE
);

-- Remove idempotency_key from transactions table
ALTER TABLE transactions
DROP COLUMN idempotency_key;