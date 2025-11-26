-- Sample data for testing the API
-- Execute this after the application creates the tables

USE product_db;

-- Insert Categories
INSERT INTO categories (name, description) VALUES
('Điện thoại', 'Các sản phẩm điện thoại di động'),
('Laptop', 'Các sản phẩm máy tính xách tay'),
('Phụ kiện', 'Phụ kiện công nghệ'),
('Tablet', 'Máy tính bảng'),
('Đồng hồ thông minh', 'Smart watches và fitness bands');

-- Insert Products
INSERT INTO products (name, description, price, quantity, sold_quantity, category_id, created_at, updated_at) VALUES
-- Điện thoại (category_id = 1)
('iPhone 15 Pro Max', 'Điện thoại cao cấp của Apple', 29990000, 50, 150, 1, NOW(), NOW()),
('Samsung Galaxy S24 Ultra', 'Flagship của Samsung', 26990000, 40, 120, 1, NOW(), NOW()),
('Xiaomi 14 Ultra', 'Flagship camera phone', 19990000, 35, 95, 1, NOW() - INTERVAL 2 DAY, NOW()),
('OPPO Find X7 Pro', 'Flagship OPPO với camera đỉnh cao', 22990000, 30, 75, 1, NOW() - INTERVAL 3 DAY, NOW()),
('Vivo X100 Pro', 'Flagship Vivo với vi xử lý mạnh mẽ', 21990000, 28, 68, 1, NOW() - INTERVAL 4 DAY, NOW()),

-- Laptop (category_id = 2)
('MacBook Pro M3', 'Laptop cao cấp cho developer', 45990000, 30, 80, 2, NOW() - INTERVAL 1 DAY, NOW()),
('Dell XPS 15', 'Laptop Windows cao cấp', 35990000, 25, 60, 2, NOW() - INTERVAL 5 DAY, NOW()),
('Asus ROG Zephyrus G14', 'Gaming laptop mỏng nhẹ', 38990000, 20, 55, 2, NOW() - INTERVAL 6 DAY, NOW()),
('Lenovo ThinkPad X1 Carbon', 'Laptop doanh nhân cao cấp', 42990000, 22, 48, 2, NOW() - INTERVAL 8 DAY, NOW()),
('HP Spectre x360', 'Laptop 2-in-1 cao cấp', 33990000, 18, 42, 2, NOW() - INTERVAL 10 DAY, NOW()),

-- Phụ kiện (category_id = 3)
('AirPods Pro 2', 'Tai nghe không dây của Apple', 6490000, 100, 200, 3, NOW(), NOW()),
('Samsung Galaxy Buds 2 Pro', 'Tai nghe không dây Samsung', 4990000, 80, 145, 3, NOW() - INTERVAL 1 DAY, NOW()),
('Apple Magic Keyboard', 'Bàn phím cao cấp cho Mac', 2790000, 60, 88, 3, NOW() - INTERVAL 2 DAY, NOW()),
('Logitech MX Master 3S', 'Chuột không dây cao cấp', 2490000, 70, 92, 3, NOW() - INTERVAL 3 DAY, NOW()),
('Anker PowerCore 20000mAh', 'Pin sạc dự phòng dung lượng cao', 890000, 150, 180, 3, NOW() - INTERVAL 4 DAY, NOW()),

-- Tablet (category_id = 4)
('iPad Pro 12.9 M2', 'Tablet cao cấp nhất của Apple', 28990000, 25, 65, 4, NOW() - INTERVAL 2 DAY, NOW()),
('Samsung Galaxy Tab S9 Ultra', 'Tablet Android cao cấp', 24990000, 20, 52, 4, NOW() - INTERVAL 5 DAY, NOW()),
('iPad Air 5', 'Tablet trung cao cấp của Apple', 15990000, 35, 78, 4, NOW() - INTERVAL 1 DAY, NOW()),
('Microsoft Surface Pro 9', 'Tablet kiêm laptop', 26990000, 18, 45, 4, NOW() - INTERVAL 7 DAY, NOW()),

-- Đồng hồ thông minh (category_id = 5)
('Apple Watch Series 9', 'Smartwatch cao cấp của Apple', 9990000, 45, 110, 5, NOW(), NOW()),
('Samsung Galaxy Watch 6', 'Smartwatch Android cao cấp', 7990000, 40, 95, 5, NOW() - INTERVAL 1 DAY, NOW()),
('Garmin Forerunner 965', 'Smartwatch thể thao chuyên nghiệp', 14990000, 25, 58, 5, NOW() - INTERVAL 6 DAY, NOW()),
('Fitbit Sense 2', 'Smartwatch theo dõi sức khỏe', 5990000, 35, 72, 5, NOW() - INTERVAL 3 DAY, NOW());

-- Verify data
SELECT 'Categories count:' as info, COUNT(*) as count FROM categories
UNION ALL
SELECT 'Products count:', COUNT(*) FROM products;

-- Show top 10 best selling products
SELECT name, sold_quantity FROM products ORDER BY sold_quantity DESC LIMIT 10;

-- Show products created within 7 days
SELECT name, created_at FROM products 
WHERE created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY)
ORDER BY created_at DESC 
LIMIT 10;
