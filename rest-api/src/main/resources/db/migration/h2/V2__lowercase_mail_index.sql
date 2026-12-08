-- В H2 нет partial index (CREATE INDEX ... WHERE), поэтому для тестов
-- достаточно удалить обычный индекс из V1. Уникальность проверяется
-- PostgreSQL-миграцией в продовой конфигурации.
DROP INDEX IF EXISTS idx_ad_users_mail;
