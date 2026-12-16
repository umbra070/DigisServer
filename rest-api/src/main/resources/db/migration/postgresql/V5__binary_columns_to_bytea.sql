-- V5: Convert binary AD attributes from VARCHAR to BYTEA for raw byte[] storage.

-- Только PK ссылается на object_guid — остальные индексы не трогаем
ALTER TABLE ad_users DROP CONSTRAINT IF EXISTS ad_users_pkey;

ALTER TABLE ad_users ALTER COLUMN object_guid          TYPE BYTEA USING decode(replace(object_guid, '-', ''), 'hex');
ALTER TABLE ad_users ALTER COLUMN ms_exch_archive_guid TYPE BYTEA USING decode(replace(ms_exch_archive_guid, '-', ''), 'hex');
ALTER TABLE ad_users ALTER COLUMN ms_exch_mailbox_guid TYPE BYTEA USING decode(replace(ms_exch_mailbox_guid, '-', ''), 'hex');
ALTER TABLE ad_users ALTER COLUMN object_sid           TYPE BYTEA USING NULL::bytea;

-- object_sid: пока оставляем VARCHAR — коннектор пишет туда SDDL-строку (S-1-5-...).
-- Конвертируем отдельной миграцией, когда коннектор начнёт возвращать byte[].

-- ms_exch_*_hash: уже BYTEA после V4 — повторно не конвертируем.

ALTER TABLE ad_users ADD PRIMARY KEY (object_guid);