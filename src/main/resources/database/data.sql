
-- Initial Products

INSERT INTO products (name, description, price, stock)
SELECT
    'Laptop',
    'Core i5 laptop for everyday use',
    850.00,
    10
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Laptop'
);

INSERT INTO products (name, description, price, stock)
SELECT
    'Wireless Mouse',
    'Wireless optical mouse',
    25.00,
    50
WHERE NOT EXISTS (
    SELECT 1 FROM products WHERE name = 'Wireless Mouse'
);

INSERT INTO products (name, description, price, stock)
SELECT
    'Mechanical Keyboard',
    'RGB mechanical keyboard',
    65.00,
    20
WHERE NOT EXISTS (
    SELECT 1 FROM products
    WHERE name = 'Mechanical Keyboard'
);
