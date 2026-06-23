-- Phase 2 (Contract): Drop the legacy 'email_address' column.
-- Safe only after all app instances have been updated to the new version
-- that reads and writes exclusively from 'email'.
ALTER TABLE user_profiles DROP COLUMN email_address;
