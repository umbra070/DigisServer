ALTER TABLE ad_users ALTER COLUMN ms_exch_blocked_senders_hash    TYPE BYTEA USING NULL;
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_recipients_hash    TYPE BYTEA USING NULL;
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_sender_hash        TYPE BYTEA USING NULL;
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_senders_hash       TYPE BYTEA USING NULL;