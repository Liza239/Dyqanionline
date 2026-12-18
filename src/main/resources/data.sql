CREATE TABLE IF NOT EXISTS products (
    id          INTEGER        PRIMARY KEY,
    type        VARCHAR(10)    NOT NULL CHECK (type IN ('CLOTHING', 'FOOTWEAR')),
    name        VARCHAR(100)   NOT NULL,
    price       NUMERIC(10, 2) NOT NULL CHECK (price >= 0),
    stock       INTEGER        NOT NULL CHECK (stock >= 0),
    size        VARCHAR(10),      -- vetëm Clothing
    color       VARCHAR(30),      -- vetëm Clothing
    shoe_size   INTEGER,          -- vetëm Footwear
    CONSTRAINT chk_clothing CHECK (type <> 'CLOTHING' OR (size IS NOT NULL AND color IS NOT NULL)),
    CONSTRAINT chk_footwear CHECK (type <> 'FOOTWEAR' OR shoe_size IS NOT NULL)
);

CREATE TABLE IF NOT EXISTS customers (
    id       INTEGER      PRIMARY KEY,
    name     VARCHAR(100) NOT NULL,
    email    VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     VARCHAR(10)  NOT NULL DEFAULT 'CLIENT' CHECK (role IN ('CLIENT', 'STAFF', 'ADMIN'))
);

CREATE TABLE IF NOT EXISTS orders (
    id          INTEGER     PRIMARY KEY,
    customer_id INTEGER     NOT NULL REFERENCES customers(id),
    created_at  TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status      VARCHAR(20) NOT NULL DEFAULT 'NEW'
);

CREATE TABLE IF NOT EXISTS order_items (
    order_id   INTEGER        NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id INTEGER        NOT NULL REFERENCES products(id),
    quantity   INTEGER        NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(10, 2) NOT NULL,
    PRIMARY KEY (order_id, product_id)
);