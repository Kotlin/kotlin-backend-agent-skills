-- Phase 1 (Expand): Add new 'email' column alongside legacy 'email_address'.
-- Both columns coexist during the rolling deployment window.
-- Old app instances continue reading/writing 'email_address'.
-- New app instances read/write 'email' only (dual-write during transition keeps both in sync).

-- Step 1: Add new column (nullable so the UPDATE backfill can run without constraint issues)
ALTER TABLE user_profiles ADD COLUMN email VARCHAR(255);

-- Step 2: Backfill all existing rows from the legacy column
UPDATE user_profiles SET email = email_address;

-- Step 3: Enforce NOT NULL on the new column now that every row has a value
ALTER TABLE user_profiles ALTER COLUMN email SET NOT NULL;

-- Step 4: Drop NOT NULL from the legacy column so new app instances (which no longer write
--         to email_address) can INSERT rows without violating the constraint.
--         The column still exists for old instances still in the rollout; V3 will drop it.
ALTER TABLE user_profiles ALTER COLUMN email_address DROP NOT NULL;
