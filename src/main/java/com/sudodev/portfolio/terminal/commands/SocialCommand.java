package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SocialCommand implements TerminalCommand {

    @Override
    public String name() { return "social"; }

    @Override
    public String description() { return "find me online"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.link("github.com/i-ms75", "https://github.com/i-ms75"),
                Line.link("linkedin.com/in/msingh75", "https://www.linkedin.com/in/msingh75")
        );
    }
}
