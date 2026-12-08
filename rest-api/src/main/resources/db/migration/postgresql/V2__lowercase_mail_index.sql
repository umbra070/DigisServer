DROP INDEX IF EXISTS idx_ad_users_mail;
CREATE UNIQUE INDEX idx_ad_users_mail ON ad_users (lower(mail))
    WHERE mail IS NOT NULL AND is_deleted = false;