package com.duync.smart_wms_service.common.service;

import com.duync.smart_wms_service.common.model.dto.IdempotencyAcquireDto;

/**
 * Interface quản lý vòng đời khóa idempotency (xin khóa, đánh dấu hoàn tất, nhả khóa khi lỗi).
 */
public interface IdempotencyService {

    IdempotencyAcquireDto tryAcquire(
            String actor,
            String httpMethod,
            String requestPath,
            String idempotencyKey,
            String requestHash,
            int lockSeconds,
            int ttlSeconds);

    void markCompleted(Long recordId, int httpStatus, String responseBody);

    void deleteErrorRecord(Long recordId);
}
