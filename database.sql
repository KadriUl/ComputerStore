IF DB_ID('ComputerStore') IS NULL
    CREATE DATABASE ComputerStore;
GO

USE ComputerStore;
GO

IF OBJECT_ID('dbo.products', 'U') IS NULL
BEGIN
    CREATE TABLE products (
        id INT PRIMARY KEY,
        name NVARCHAR(100) NOT NULL,
        category NVARCHAR(50) NOT NULL,
        brand NVARCHAR(50) NOT NULL,
        price DECIMAL(10,2) NOT NULL,
        quantity INT NOT NULL
    );

    INSERT INTO products
        (id, name, category, brand, price, quantity)
    VALUES
        (1, N'Ryzen 5 7600', N'Процесор', N'AMD', 389.99, 12),
        (2, N'Core i5-14400F', N'Процесор', N'Intel', 359.99, 8),
        (3, N'RTX 4060', N'Видеокарта', N'ASUS', 649.99, 5),
        (4, N'RX 7600', N'Видеокарта', N'Sapphire', 549.99, 7),
        (5, N'16GB DDR5', N'RAM памет', N'Kingston', 119.99, 20),
        (6, N'970 EVO Plus 1TB', N'SSD', N'Samsung', 159.99, 15),
        (7, N'B650 Gaming', N'Дънна платка', N'MSI', 299.99, 6),
        (8, N'650W Bronze', N'Захранване', N'Corsair', 129.99, 10);
END;
GO

SELECT * FROM products ORDER BY id;
