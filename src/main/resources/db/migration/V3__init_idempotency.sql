-- =====================================================================
-- V3: INITIALIZE IDEMPOTENCY KEYS TABLE (SHARED INFRASTRUCTURE)
-- =====================================================================

CREATE TABLE IF NOT EXISTS sys_idempotency_keys (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    idempotency_key  VARCHAR(100) NOT NULL,
    actor            VARCHAR(100) NOT NULL,
    http_method      VARCHAR(10)  NOT NULL,
    request_path     VARCHAR(255) NOT NULL,
    request_hash     VARCHAR(64)  NOT NULL,
    status           VARCHAR(20)  NOT NULL,
    http_status      INT          NULL,
    response_body    MEDIUMTEXT   NULL,
    locked_until     DATETIME(6)  NOT NULL,
    expires_at       DATETIME(6)  NOT NULL,
    created_at       DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    CONSTRAINT uk_idempotency_scope UNIQUE (actor, http_method, request_path, idempotency_key),
    INDEX idx_idempotency_expires (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
