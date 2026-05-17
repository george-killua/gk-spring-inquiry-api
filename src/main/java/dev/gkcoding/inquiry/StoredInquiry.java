package dev.gkcoding.inquiry;

import java.time.Instant;
import java.util.UUID;

public record StoredInquiry(
    UUID id,
    Instant createdAt,
    ProjectInquiry inquiry
) {}
