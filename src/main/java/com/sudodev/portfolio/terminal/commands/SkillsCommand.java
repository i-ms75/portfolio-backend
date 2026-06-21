package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SkillsCommand implements TerminalCommand {

    @Override
    public String name() { return "skills"; }

    @Override
    public String description() { return "my tech stack"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.heading("Core"),
                Line.text("Python · JavaScript · Java · SQL"),
                Line.blank(),
                Line.heading("Integration & Cloud"),
                Line.text("FastAPI · Azure · AWS · Docker · Redis · Kafka"),
                Line.blank(),
                Line.heading("Frontend"),
                Line.text("React · Tailwind CSS · REST APIs")
        );
    }
}
