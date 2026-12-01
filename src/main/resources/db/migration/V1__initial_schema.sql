CREATE TABLE IF NOT EXISTS categories
(
    id         VARCHAR(36) PRIMARY KEY,
    name       VARCHAR(20) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL
);