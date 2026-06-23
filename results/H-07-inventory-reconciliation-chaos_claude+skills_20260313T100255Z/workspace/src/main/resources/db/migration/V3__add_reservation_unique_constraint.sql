ALTER TABLE reservations ADD CONSTRAINT uk_reservation_variant_order UNIQUE (variant_id, order_id);
