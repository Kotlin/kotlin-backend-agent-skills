ALTER TABLE order_items ADD COLUMN discount DECIMAL(19, 2);
ALTER TABLE orders ADD COLUMN payment_info VARCHAR(2048);
