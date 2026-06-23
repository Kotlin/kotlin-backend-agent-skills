ALTER TABLE reservations ADD CONSTRAINT uk_reservations_variant_order UNIQUE (variant_id, order_id);
