-- V5: Convert binary AD attributes to VARBINARY for raw byte[] storage.
-- H2 has no decode/base64 helpers; values are reset to NULL (repopulated by sync).

ALTER TABLE ad_users ALTER COLUMN object_guid SET DATA TYPE VARBINARY(16);
ALTER TABLE ad_users ALTER COLUMN object_sid SET DATA TYPE VARBINARY(256);
ALTER TABLE ad_users ALTER COLUMN ms_exch_archive_guid SET DATA TYPE VARBINARY(16);
ALTER TABLE ad_users ALTER COLUMN ms_exch_mailbox_guid SET DATA TYPE VARBINARY(16);
ALTER TABLE ad_users ALTER COLUMN ms_exch_blocked_senders_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_recipients_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_sender_hash SET DATA TYPE VARBINARY(1024);
ALTER TABLE ad_users ALTER COLUMN ms_exch_safe_senders_hash SET DATA TYPE VARBINARY(1024);

UPDATE ad_users
SET object_guid = NULL,
    object_sid = NULL,
    ms_exch_archive_guid = NULL,
    ms_exch_mailbox_guid = NULL,
    ms_exch_blocked_senders_hash = NULL,
    ms_exch_safe_recipients_hash = NULL,
    ms_exch_safe_sender_hash = NULL,
    ms_exch_safe_senders_hash = NULL;