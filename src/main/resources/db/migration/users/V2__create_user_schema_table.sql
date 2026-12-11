CREATE TABLE users.account
(
    id            uuid PRIMARY KEY,
    email         VARCHAR(254) NOT NULL,
    phone_number  VARCHAR      NOT NULL,
    password_hash VARCHAR      NOT NULL,
    created_at    timestamptz  NOT NULL DEFAULT now(),

    CONSTRAINT uq_account_email
        UNIQUE (email),

    CONSTRAINT chk_account_email_lowercase
        CHECK (email = lower(email)),

    CONSTRAINT chk_account_email_nonblank
        CHECK (email !~ '^[[:space:]]*$'),

    CONSTRAINT uq_account_phone_number
        UNIQUE (phone_number),

    CONSTRAINT chk_account_phone_number_format
        CHECK (phone_number ~ '^\+[1-9][0-9]{1,14}$'),

    CONSTRAINT chk_account_password_hash_nonblank
        CHECK (password_hash !~ '^[[:space:]]*$')
)