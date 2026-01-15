CREATE DATABASE order_billing_db;
CREATE TABLE Orders(order_id int,customer_name varchar(50), order_amount float, tax_percentage float, order_date date);
INSERT INTO Orders VALUE(11, 'shravani', 350.00, 5.0, '2026-01-12');
INSERT INTO Orders VALUE(12, 'silvi', 400.00, 2.0, '2026-01-10');
INSERT INTO Orders VALUE(13, 'tanvi', 530.00, 6.0, '2026-01-11');
SELECT * FROM Orders;