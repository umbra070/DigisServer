CREATE TABLE ad_users (
                          object_guid              VARCHAR(36)  NOT NULL PRIMARY KEY,
                          distinguished_name       VARCHAR(1024),
                          surname                  VARCHAR(255),
                          first_name               VARCHAR(255),
                          full_name                VARCHAR(255),
                          display_name             VARCHAR(255),
                          mail                     VARCHAR(255),
                          sam_account_name         VARCHAR(255),
                          user_principal_name      VARCHAR(255),
                          department               VARCHAR(255),
                          title                    VARCHAR(255),
                          manager_dn               VARCHAR(1024),
                          telephone_number         VARCHAR(64),
                          mobile                   VARCHAR(64),
                          company                  VARCHAR(255),
                          office                   VARCHAR(255),
                          ms_exch_mailbox_guid     VARCHAR(255),
                          legacy_exchange_dn       VARCHAR(1024),
                          when_created             VARCHAR(64),
                          when_changed             VARCHAR(64),
                          usn_changed              BIGINT,
                          is_deleted               BOOLEAN      NOT NULL DEFAULT FALSE,
                          synced_at                TIMESTAMP    NOT NULL
);

CREATE INDEX idx_ad_users_department ON ad_users (department);
CREATE INDEX idx_ad_users_mail       ON ad_users (mail);
CREATE INDEX idx_ad_users_sam        ON ad_users (sam_account_name);
CREATE INDEX idx_ad_users_deleted    ON ad_users (is_deleted);

CREATE TABLE sync_state (
                            entity_type   VARCHAR(32)  NOT NULL PRIMARY KEY,
                            last_usn      BIGINT       NOT NULL,
                            last_sync_at  TIMESTAMP    NOT NULL
);