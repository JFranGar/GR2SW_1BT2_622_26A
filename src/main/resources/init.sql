CREATE TABLE IF NOT EXISTS users (
                                     id SERIAL PRIMARY KEY,
                                     username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    address VARCHAR(255),
    city VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS products (
                                        id SERIAL PRIMARY KEY,
                                        name VARCHAR(100) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    type VARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    description TEXT,
    image_url VARCHAR(255)
    );

CREATE TABLE IF NOT EXISTS orders (
                                      id SERIAL PRIMARY KEY,
                                      user_id INT REFERENCES users(id),
    total DECIMAL(10,2),
    iva DECIMAL(10,2),
    shipping_cost DECIMAL(10,2),
    grand_total DECIMAL(10,2),
    status VARCHAR(30) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS order_items (
                                           id SERIAL PRIMARY KEY,
                                           order_id INT REFERENCES orders(id),
    product_id INT REFERENCES products(id),
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL
    );

-- Datos de prueba
INSERT INTO products (name, brand, type, price, stock, description, image_url) VALUES
                                                                                   ('iPhone 15 Pro', 'Apple', 'Smartphone', 1299.99, 10, 'El último iPhone con chip A17 Pro', 'https://via.placeholder.com/200x200?text=iPhone15Pro'),
                                                                                   ('Samsung Galaxy S24', 'Samsung', 'Smartphone', 999.99, 15, 'Flagship de Samsung con IA integrada', 'https://via.placeholder.com/200x200?text=GalaxyS24'),
                                                                                   ('Xiaomi 14', 'Xiaomi', 'Smartphone', 699.99, 20, 'Potente y económico con cámara Leica', 'https://via.placeholder.com/200x200?text=Xiaomi14'),
                                                                                   ('iPad Pro 12.9', 'Apple', 'Tablet', 1099.99, 8, 'Tablet profesional con chip M2', 'https://via.placeholder.com/200x200?text=iPadPro'),
                                                                                   ('Samsung Galaxy Tab S9', 'Samsung', 'Tablet', 799.99, 12, 'Tablet premium Android', 'https://via.placeholder.com/200x200?text=TabS9'),
                                                                                   ('Apple Watch Series 9', 'Apple', 'Smartwatch', 399.99, 25, 'Smartwatch con detección de caídas', 'https://via.placeholder.com/200x200?text=AppleWatch'),
                                                                                   ('Samsung Galaxy Watch 6', 'Samsung', 'Smartwatch', 299.99, 18, 'Smartwatch con monitoreo de salud', 'https://via.placeholder.com/200x200?text=GalaxyWatch'),
                                                                                   ('OnePlus 12', 'OnePlus', 'Smartphone', 799.99, 10, 'Carga rápida 100W y pantalla AMOLED', 'https://via.placeholder.com/200x200?text=OnePlus12');