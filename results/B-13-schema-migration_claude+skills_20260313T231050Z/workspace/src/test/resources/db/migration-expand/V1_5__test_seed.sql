-- Test seed: insert rows at V1 schema state (email_address only).
-- After V2 runs and backfills, these rows must have email == email_address.
INSERT INTO user_profiles (user_name, email_address, bio, created_at)
VALUES
    ('seed_user1', 'seed1@example.com', 'Bio for seed user 1', CURRENT_TIMESTAMP),
    ('seed_user2', 'seed2@example.com', NULL,                  CURRENT_TIMESTAMP);
