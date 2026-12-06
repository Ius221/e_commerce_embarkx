ALTER TABLE products
    ADD COLUMN user_id CHAR(36);

ALTER TABLE products
    ADD CONSTRAINT fk_product_user
        FOREIGN KEY (user_id)
            REFERENCES users(id);