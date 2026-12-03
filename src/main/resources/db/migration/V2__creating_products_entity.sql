CREATE TABLE products
(
    id          VARCHAR(36) PRIMARY KEY,
    name        VARCHAR(150)  NOT NULL,
    description VARCHAR(1000) NOT NULL,
    quantity    INT           NOT NULL,
    discount INT,
    price DOUBLE NOT NULL,
    category_id VARCHAR(36),
    created_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_products_category
        FOREIGN KEY (category_id)
            REFERENCES categories (id),
    CONSTRAINT chk_product_price
        CHECK (price >= 5.0)
);