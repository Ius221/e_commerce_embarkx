
-- ==========================================
-- USERS TABLE
-- ==========================================

CREATE TABLE users (
    id VARCHAR(36) PRIMARY KEY,
    username VARCHAR(255),
    email VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    phone_number BIGINT,
    role VARCHAR(30),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);


-- ==========================================
-- ADDRESSES TABLE
-- ==========================================

CREATE TABLE addresses (
    id VARCHAR(36) PRIMARY KEY,
    address_line1 VARCHAR(255) NOT NULL,
    address_line2 VARCHAR(255),
    landmark VARCHAR(150),
    city VARCHAR(100) NOT NULL,
    district VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    address_type VARCHAR(30),
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    recipient_name VARCHAR(150),
    recipient_phone VARCHAR(20),
    user_id VARCHAR(36),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_address_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
);

-- ==========================================
-- ENUM VALUES (APPLICATION LEVEL)
-- ==========================================

-- UserRole:
-- ROLE_USER
-- ROLE_ADMIN
-- ROLE_SELLER

-- AddressType:
-- HOME
-- WORK
-- OTHER
