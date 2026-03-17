CREATE DATABASE ProductManagement;
USE ProductManagement;

CREATE TABLE product(
                        product_id int primary key auto_increment,
                        product_name varchar(100) not null unique,
                        product_price float check (product_price > 0),
                        product_title varchar(200) not null,
                        product_created date not null,
                        product_catalog varchar(100) not null,
                        product_status bit default 0
);

-- Thủ tục lưu trữ
-- Lấy tất cả thông tin sản phẩm
DELIMITER $$
CREATE PROCEDURE sp_get_all_product()
BEGIN
SELECT * FROM product;
end $$


DELIMITER ;

-- thêm mới sản phẩm

DELIMITER $$
CREATE PROCEDURE sp_add_product( IN
                                     p_product_name varchar(100),
                                 p_product_price float,
                                 p_product_title varchar(200),
                                 p_product_created date,
                                 p_product_catalog varchar(100),
                                 p_product_status bit

)
BEGIN
INSERT INTO product(product_name,
                    product_price,
                    product_title,
                    product_created,
                    product_catalog,
                    product_status)
    VALUE (p_product_name,
                   p_product_price,
                   p_product_title,
                   p_product_created,
                   p_product_catalog,
                   p_product_status);
end $$

DELIMITER ;

-- Thủ tục update

DELIMITER $$
CREATE PROCEDURE sp_update_product(
    IN
        p_product_id int,
    p_product_name varchar(100),
    p_product_price float,
    p_product_title varchar(200),
    p_product_created date,
    p_product_catalog varchar(100),
    p_product_status bit
)
BEGIN
UPDATE product SET product_name = p_product_name,
                   product_price = p_product_price,
                   product_title = p_product_title,
                   product_created = p_product_created,
                   product_catalog = p_product_catalog,
                   product_status = p_product_status WHERE product_id = p_product_id;
end $$
DELIMITER ;

-- Thủ tục xóa sản phẩm

DELIMITER $$
CREATE PROCEDURE sp_delete_product(IN p_product_id int)
BEGIN
DELETE FROM product WHERE product_id = p_product_id;
end $$
DELIMITER ;

-- Lấy thông tin sản phẩm theo mã
DELIMITER $$
CREATE PROCEDURE sp_find_product_by_product_id(IN p_product_id int)
BEGIN
SELECT * FROM product WHERE product_id = p_product_id;
end $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE sp_find_product_by_product_name(IN p_product_name varchar(100))
BEGIN
SELECT * FROM product WHERE product_name LIKE CONCAT('%'+p_product_name+'%');
end $$
DELIMITER ;
