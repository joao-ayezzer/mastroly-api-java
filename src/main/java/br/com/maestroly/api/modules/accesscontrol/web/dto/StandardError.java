package br.com.maestroly.api.modules.accesscontrol.web.dto;

import java.time.Instant;

public record StandardError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
