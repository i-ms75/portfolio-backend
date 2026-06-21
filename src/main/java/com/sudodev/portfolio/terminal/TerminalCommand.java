package com.sudodev.portfolio.terminal;

import com.sudodev.portfolio.terminal.dto.Line;

import java.util.List;

/**
 * A single terminal command. Each implementation is a Spring bean; {@link TerminalService}
 * discovers them all and indexes them by {@link #name()}. Add a command = add a bean.
 */
public interface TerminalCommand {

    /** The command keyword, e.g. {@code "whoami"} (lower-case, no spaces). */
    String name();

    /** One-line description shown by {@code help}. */
    String description();

    /** Produce the output lines. {@code args} are the whitespace-split tokens after the name. */
    List<Line> execute(List<String> args);
}
