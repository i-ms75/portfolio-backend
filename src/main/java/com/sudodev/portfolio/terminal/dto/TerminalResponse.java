package com.sudodev.portfolio.terminal.dto;

import java.util.List;

/**
 * Terminal output envelope.
 *
 * @param command  echo of the command that was run (for rendering / debugging)
 * @param lines    output lines, in display order
 * @param exitCode shell-style status: 0 ok, 1 error, 127 command not found
 */
public record TerminalResponse(String command, List<Line> lines, int exitCode) {}
