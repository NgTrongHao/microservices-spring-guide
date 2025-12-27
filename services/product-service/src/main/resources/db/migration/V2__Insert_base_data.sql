-- 1. Chèn dữ liệu vào bảng CATEGORIES (Danh mục)
-- Chúng ta gán cứng ID để dễ tham chiếu ở bảng products
INSERT INTO categories (id, name) VALUES (nextval('category_id_seq'), 'Ô tô Sedan');
INSERT INTO categories (id, name) VALUES (nextval('category_id_seq'), 'Ô tô SUV/Crossover');
INSERT INTO categories (id, name) VALUES (nextval('category_id_seq'), 'Xe Máy Tay Ga');
INSERT INTO categories (id, name) VALUES (nextval('category_id_seq'), 'Xe Máy Số/Côn Tay');
INSERT INTO categories (id, name) VALUES (nextval('category_id_seq'), 'Xe Phân Khối Lớn (PKL)');

-- ---------------------------------------------------------

-- 2. Chèn dữ liệu vào bảng PRODUCTS (Sản phẩm)
-- Lưu ý: category_id phải khớp với id ở bảng categories bên trên
INSERT INTO products (id, name, description, available_quantity, price, category_id)
VALUES
-- Danh mục 1: Ô tô Sedan
(nextval('product_id_seq'), 'Toyota Camry 2.5Q', 'Sedan hạng D, thiết kế sang trọng, nội thất cao cấp', 10, 1450000000, 1),
(nextval('product_id_seq'), 'Mazda 3 Luxury', 'Sedan hạng C, thiết kế KODO trẻ trung', 25, 750000000, 1),
(nextval('product_id_seq'), 'Honda Civic RS', 'Sedan đậm chất thể thao, động cơ tăng áp 1.5L', 15, 870000000, 1),

-- Danh mục 2: Ô tô SUV/Crossover
(nextval('product_id_seq'), 'Ford Everest Titanium', 'SUV 7 chỗ gầm cao, động cơ Bi-Turbo mạnh mẽ', 8, 1499000000, 2),
(nextval('product_id_seq'), 'Hyundai Santa Fe', 'SUV đô thị, trang bị nhiều công nghệ thông minh', 12, 1350000000, 2),
(nextval('product_id_seq'), 'VinFast VF 8', 'SUV điện thông minh, thiết kế hiện đại', 50, 1200000000, 2),
(nextval('product_id_seq'), 'Range Rover Defender', 'SUV hạng sang, khả năng off-road đỉnh cao', 5, 8000000000, 2),

-- Danh mục 3: Xe Máy Tay Ga
(nextval('product_id_seq'), 'Honda SH 150i', 'Vua xe tay ga cao cấp tại Việt Nam', 100, 110000000, 3),
(nextval('product_id_seq'), 'Vespa Sprint S', 'Phong cách Ý, đèn pha LED vuông cá tính', 40, 95000000, 3),
(nextval('product_id_seq'), 'Yamaha Grande Hybrid', 'Xe tay ga tiết kiệm nhiên liệu, cốp rộng', 60, 52000000, 3),

-- Danh mục 4: Xe Máy Số/Côn Tay
(nextval('product_id_seq'), 'Yamaha Exciter 155 VVA', 'Ông vua côn tay đường phố, động cơ 155cc', 80, 55000000, 4),
(nextval('product_id_seq'), 'Honda Winner X', 'Thiết kế khí động học, phanh ABS an toàn', 90, 48000000, 4),

-- Danh mục 5: Xe Phân Khối Lớn (PKL)
(nextval('product_id_seq'), 'Kawasaki Ninja ZX-10R', 'Superbike 1000cc, công nghệ đường đua', 2, 729000000, 5),
(nextval('product_id_seq'), 'BMW R 1250 GS', 'Ông hoàng Adventure, chuyên trị đường trường', 3, 699000000, 5),
(nextval('product_id_seq'), 'Ducati Panigale V4', 'Tuyệt tác thiết kế Ý, động cơ V4 mạnh mẽ', 1, 950000000, 5);