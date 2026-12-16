ALTER TABLE ad_computers ALTER COLUMN object_sid SET DATA TYPE VARBINARY(256);
ALTER TABLE ad_computers ALTER COLUMN object_guid SET DATA TYPE VARBINARY(16);

UPDATE ad_computers
SET object_guid = NULL,
    object_sid = NULL;
