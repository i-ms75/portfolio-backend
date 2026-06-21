package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WhoamiCommand implements TerminalCommand {

    @Override
    public String name() { return "whoami"; }

    @Override
    public String description() { return "who is this?"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.text("Manmohan Kushwaha"),
                Line.muted("Software Engineer @ Novo Nordisk · 3+ years"),
                Line.blank(),
                Line.muted("I connect systems by day and theorize about quantum entanglement by night.")
        );
    }
}
