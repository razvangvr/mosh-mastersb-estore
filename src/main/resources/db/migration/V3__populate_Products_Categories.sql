-- Flyway migration script to insert test users and their profiles

-- Insert sample categories
INSERT INTO categories (id, name) VALUES
    (1, 'Electronics'),
    (2, 'Books'),
    (3, 'Bricolaj');

-- Ensure AUTO_INCREMENT continues after the seeded IDs (MySQL)
ALTER TABLE categories AUTO_INCREMENT = 4;

-- Insert sample products
INSERT INTO products (id, name, price, `description`, category_id) VALUES
    (1, 'Wireless Mouse',        19.99, 'Ergonomic wireless mouse with 2.4GHz receiver.',                 1),
    (2, 'Mechanical Keyboard',   59.99, 'Backlit mechanical keyboard with blue switches.',                1),
    (3, 'Spring Boot in Action', 39.90, 'Comprehensive guide to building apps with Spring Boot.',         2),
    (4, 'Stainless Steel Pan',   24.50, 'Non-stick stainless steel frying pan, 28cm diameter.',           3),
    (5, 'Ceramic Coffee Mug',     9.95, '350ml ceramic mug suitable for hot and cold beverages.',         3);

-- Ensure AUTO_INCREMENT continues after the seeded IDs (MySQL)
ALTER TABLE products AUTO_INCREMENT = 6;
