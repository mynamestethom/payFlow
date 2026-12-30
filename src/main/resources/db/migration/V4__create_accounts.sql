CREATE TABLE accounts
(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    balance NUMERIC(19,2) NOT NULL DEFAULT 0 CHECK(balance >= 0),
    created_at TIMESTAMPTZ NOT NULL,
    status VARCHAR(20) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    CONSTRAINT fk_accounts_owner
    FOREIGN KEY (owner_id)
    REFERENCES users(id)
    ON DELETE RESTRICT
);