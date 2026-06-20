-- 业务表结构（MySQL 8，utf8mb4）

CREATE TABLE IF NOT EXISTS t_user (
    id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(64)  DEFAULT NULL,
    age         INT          DEFAULT NULL,
    phone       VARCHAR(32)  DEFAULT NULL,
    img         VARCHAR(512) DEFAULT NULL,
    username    VARCHAR(64)  NOT NULL,
    password    VARCHAR(128) NOT NULL,
    UNIQUE KEY uk_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_admin (
    id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(64)  DEFAULT NULL,
    username    VARCHAR(64)  NOT NULL,
    password    VARCHAR(128) NOT NULL,
    img         VARCHAR(512) DEFAULT NULL,
    phone       VARCHAR(32)  DEFAULT NULL,
    UNIQUE KEY uk_admin_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_car (
    id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(128) DEFAULT NULL,
    img         VARCHAR(512) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_car_info (
    id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    car_id      BIGINT       DEFAULT NULL,
    name        VARCHAR(128) DEFAULT NULL,
    color       VARCHAR(64)  DEFAULT NULL,
    brand_name  VARCHAR(128) DEFAULT NULL,
    img         VARCHAR(512) DEFAULT NULL,
    descript    TEXT,
    count       INT          DEFAULT 0,
    price       DOUBLE       DEFAULT NULL,
    KEY idx_car_info_car_id (car_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_accessory_info (
    id                INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    accessory_name    VARCHAR(128) DEFAULT NULL,
    accessory_content TEXT,
    accessory_price   DOUBLE       DEFAULT NULL,
    accessory_img     VARCHAR(512) DEFAULT NULL,
    accessory_type    VARCHAR(64)  DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_car_insurance (
    id                 INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    insurance_name     VARCHAR(128) DEFAULT NULL,
    insurance_content  TEXT,
    insurance_price    FLOAT        DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_necessary_expenses (
    id               INT          NOT NULL AUTO_INCREMENT PRIMARY KEY,
    necessary_name   VARCHAR(128) DEFAULT NULL,
    necessary_price  FLOAT        DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_subsidy (
    id     INT   NOT NULL AUTO_INCREMENT PRIMARY KEY,
    money  FLOAT DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_order (
    id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    price       DOUBLE       DEFAULT NULL,
    create_time DATETIME     DEFAULT NULL,
    pay_time    DATETIME     DEFAULT NULL,
    status      VARCHAR(32)  DEFAULT NULL,
    remark      VARCHAR(255) DEFAULT NULL,
    user_id     BIGINT       DEFAULT NULL,
    pay_status  VARCHAR(64)  DEFAULT NULL,
    deposit     DOUBLE       DEFAULT NULL,
    KEY idx_order_user_id (user_id),
    KEY idx_order_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_order_info (
    id             BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    order_id       BIGINT       DEFAULT NULL,
    car            VARCHAR(128) DEFAULT NULL,
    count          INT          DEFAULT NULL,
    price          DOUBLE       DEFAULT NULL,
    total_price    DOUBLE       DEFAULT NULL,
    address        VARCHAR(512) DEFAULT NULL,
    insurance_ids  VARCHAR(512) DEFAULT NULL,
    accessory_ids  VARCHAR(512) DEFAULT NULL,
    necessary_ids  VARCHAR(512) DEFAULT NULL,
    contract_info  VARCHAR(512) DEFAULT NULL,
    car_info_id    BIGINT       DEFAULT NULL,
    KEY idx_order_info_order_id (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS t_comment (
    id           BIGINT   NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id      BIGINT   DEFAULT NULL,
    car_info_id  BIGINT   DEFAULT NULL,
    content      TEXT,
    create_time  DATETIME DEFAULT NULL,
    KEY idx_comment_car_info_id (car_info_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
