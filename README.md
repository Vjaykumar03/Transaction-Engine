# Transaction Processing Engine

A backend system designed to reliably process financial transactions under real-world constraints.

It separates request submission from execution, ensuring that once a transaction is accepted, the system takes full responsibility for completing it correctly — even in the presence of failures.

The engine uses an immutable double-entry ledger as the source of truth, enforces idempotency to prevent duplicate operations, and applies strict concurrency control to avoid race conditions such as double spending. Transactions are executed asynchronously, while a recovery mechanism continuously re-drives incomplete work after crashes or interruptions.

The system is built around a simple principle: correctness first. Every operation is atomic, consistent, and recoverable, making the behavior predictable even under failure scenarios.

This project focuses on the core transaction lifecycle and system design patterns behind reliable financial processing systems, not on user-facing concerns like authentication or UI.
