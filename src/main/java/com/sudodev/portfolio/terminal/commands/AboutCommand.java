package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AboutCommand implements TerminalCommand {

    @Override
    public String name() { return "about"; }

    @Override
    public String description() { return "a bit about me"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.heading("About"),
                Line.text("Three years in, I've found software engineering is a lot like physics —"),
                Line.text("both are about finding elegant patterns in chaos."),
                Line.blank(),
                Line.heading("What I do"),
                Line.text("🔗 Building scalable APIs & microservices at Novo Nordisk"),
                Line.text("🚀 Designing data pipelines & integration architectures"),
                Line.text("☁️  Orchestrating cloud infrastructure on Azure & AWS"),
                Line.text("🧠 Exploring quantum mechanics in my spare time"),
                Line.text("🏍️  Carving mountain roads on my motorcycle")
        );
    }
}
