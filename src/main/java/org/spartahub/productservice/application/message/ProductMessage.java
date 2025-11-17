package org.spartahub.productservice.application.message;

import java.time.LocalDateTime;

public record ProductMessage(
        String content,
        LocalDateTime createdAt
) {}
