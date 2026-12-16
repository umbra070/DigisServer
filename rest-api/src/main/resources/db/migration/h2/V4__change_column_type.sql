ALTER TABLE ad_users ALTER COLUMN ms_exch_blocked_senders_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_recipients_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_sender_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_senders_hash SET DATA TYPE VARBINARY(1024);