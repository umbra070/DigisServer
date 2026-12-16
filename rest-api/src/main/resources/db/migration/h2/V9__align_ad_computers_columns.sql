-- V9: Align ad_computers columns with ComputerEntity constraints.
UPDATE ad_computers SET is_deleted = FALSE WHERE is_deleted IS NULL;

ALTER TABLE ad_computers ALTER COLUMN is_deleted SET DEFAULT FALSE;
ALTER TABLE ad_computers ALTER COLUMN is_deleted SET NOT NULL;

UPDATE ad_computers SET synced_at = CURRENT_TIMESTAMP WHERE synced_at IS NULL;
ALTER TABLE ad_computers ALTER COLUMN synced_at SET NOT NULL;
