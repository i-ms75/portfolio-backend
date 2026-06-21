package com.sudodev.portfolio.terminal;

import com.sudodev.portfolio.terminal.dto.Line;
import com.sudodev.portfolio.terminal.dto.TerminalResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Parses a raw command line, routes it to the matching {@link TerminalCommand}, and
 * builds the {@link TerminalResponse}. The command set is closed — the first token is
 * only ever matched against the registry, never executed as a real shell command.
 */
@Service
public class TerminalService {

    private static final int OK = 0;
    private static final int ERROR = 1;
    private static final int NOT_FOUND = 127;

    /** name -> command, sorted by name for a stable `help` listing. */
    private final Map<String, TerminalCommand> registry = new LinkedHashMap<>();

    public TerminalService(List<TerminalCommand> commands) {
        commands.stream()
                .sorted(Comparator.comparing(TerminalCommand::name))
                .forEach(c -> registry.put(c.name(), c));
    }

    public TerminalResponse run(String raw) {
        String input = raw == null ? "" : raw.strip();
        if (input.isEmpty()) {
            return new TerminalResponse(raw, List.of(), OK);
        }

        String[] parts = input.split("\\s+");
        String name = parts[0].toLowerCase();
        List<String> args = Arrays.asList(parts).subList(1, parts.length);

        // `help` is generated from the live registry so it can never drift.
        if (name.equals("help")) {
            return new TerminalResponse(raw, helpLines(), OK);
        }

        TerminalCommand command = registry.get(name);
        if (command == null) {
            return new TerminalResponse(raw, List.of(
                    Line.error("command not found: " + name),
                    Line.muted("Type 'help' for available commands.")
            ), NOT_FOUND);
        }

        try {
            return new TerminalResponse(raw, command.execute(args), OK);
        } catch (Exception e) {
            return new TerminalResponse(raw, List.of(
                    Line.error("error: " + e.getMessage())
            ), ERROR);
        }
    }

    private List<Line> helpLines() {
        List<Line> lines = new ArrayList<>();
        lines.add(Line.heading("Available commands"));
        registry.values().forEach(c ->
                lines.add(Line.text(String.format("  %-9s %s", c.name(), c.description()))));
        lines.add(Line.text(String.format("  %-9s %s", "help", "show this list")));
        lines.add(Line.text(String.format("  %-9s %s", "clear", "clear the screen")));
        return lines;
    }
}
