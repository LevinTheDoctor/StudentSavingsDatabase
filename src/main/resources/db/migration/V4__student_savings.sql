CREATE SEQUENCE IF NOT EXISTS revinfo_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE brand
(
    id   UUID         NOT NULL,
    name VARCHAR(255) NOT NULL,
    CONSTRAINT pk_brand PRIMARY KEY (id)
);

CREATE TABLE brand_category
(
    brand_id    UUID NOT NULL,
    category_id UUID NOT NULL,
    CONSTRAINT pk_brand_category PRIMARY KEY (brand_id, category_id)
);

CREATE TABLE category
(
    id   UUID         NOT NULL,
    name VARCHAR(255) NOT NULL,
    CONSTRAINT pk_category PRIMARY KEY (id)
);

CREATE TABLE duration
(
    id              UUID         NOT NULL,
    duartion_type   VARCHAR(255) NOT NULL,
    effective_as_od date,
    effective_until date,
    is_active       BOOLEAN      NOT NULL,
    CONSTRAINT pk_duration PRIMARY KEY (id)
);

CREATE TABLE offer
(
    id                UUID         NOT NULL,
    offer_name        VARCHAR(255) NOT NULL,
    offer_description TEXT         NOT NULL,
    offer_link        TEXT         NOT NULL,
    offer_code        TEXT         NOT NULL,
    offer_image_link  TEXT,
    brand_id          UUID         NOT NULL,
    duration_id       UUID         NOT NULL,
    provider_id       UUID         NOT NULL,
    saving_id         UUID         NOT NULL,
    CONSTRAINT pk_offer PRIMARY KEY (id)
);

CREATE TABLE offer_category
(
    category_id UUID NOT NULL,
    offer_id    UUID NOT NULL,
    CONSTRAINT pk_offer_category PRIMARY KEY (category_id, offer_id)
);

CREATE TABLE provider
(
    id   UUID         NOT NULL,
    name VARCHAR(255) NOT NULL,
    link VARCHAR(255) NOT NULL,
    CONSTRAINT pk_provider PRIMARY KEY (id)
);

CREATE TABLE revchanges
(
    rev        BIGINT NOT NULL,
    entityname VARCHAR(255)
);

CREATE TABLE revinfo
(
    rev      BIGINT NOT NULL,
    revtstmp BIGINT,
    CONSTRAINT pk_revinfo PRIMARY KEY (rev)
);

CREATE TABLE savings
(
    id             UUID         NOT NULL,
    saving_type    VARCHAR(255) NOT NULL,
    money_amount   DECIMAL(19, 4),
    money_currency VARCHAR(3),
    percentage     DECIMAL(5, 2),
    CONSTRAINT pk_savings PRIMARY KEY (id)
);

ALTER TABLE offer
    ADD CONSTRAINT FK_OFFER_ON_BRAND FOREIGN KEY (brand_id) REFERENCES brand (id);

ALTER TABLE offer
    ADD CONSTRAINT FK_OFFER_ON_DURATION FOREIGN KEY (duration_id) REFERENCES duration (id);

ALTER TABLE offer
    ADD CONSTRAINT FK_OFFER_ON_PROVIDER FOREIGN KEY (provider_id) REFERENCES provider (id);

ALTER TABLE offer
    ADD CONSTRAINT FK_OFFER_ON_SAVING FOREIGN KEY (saving_id) REFERENCES savings (id);

ALTER TABLE brand_category
    ADD CONSTRAINT fk_bracat_on_brand FOREIGN KEY (brand_id) REFERENCES brand (id);

ALTER TABLE brand_category
    ADD CONSTRAINT fk_bracat_on_category FOREIGN KEY (category_id) REFERENCES category (id);

ALTER TABLE offer_category
    ADD CONSTRAINT fk_offcat_on_category FOREIGN KEY (category_id) REFERENCES category (id);

ALTER TABLE offer_category
    ADD CONSTRAINT fk_offcat_on_offer FOREIGN KEY (offer_id) REFERENCES offer (id);

ALTER TABLE revchanges
    ADD CONSTRAINT fk_revchanges_on_default_tracking_modified_entities_changelog FOREIGN KEY (rev) REFERENCES revinfo (rev);