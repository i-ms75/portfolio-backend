package com.sudodev.portfolio.terminal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Incoming command line. The frontend handles {@code clear} and empty input locally,
 * so the API only ever receives a non-blank command.
 */
public record TerminalRequest(
        @NotBlank @Size(max = 100) String command
) {}
