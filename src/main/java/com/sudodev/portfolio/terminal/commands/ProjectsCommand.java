package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Terminal-formatted project list. Kept deliberately separate from the upcoming
 * {@code GET /api/projects} endpoint — same source content, two different formatters
 * (display lines here, structured + live GitHub data there).
 */
@Component
public class ProjectsCommand implements TerminalCommand {

    @Override
    public String name() { return "projects"; }

    @Override
    public String description() { return "things I've built"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.heading("Netflix GPT"),
                Line.text("GPT-powered movie recommendations (React, Redux, OpenAI)."),
                Line.link("→ github.com/i-ms75/NetflixGpt", "https://github.com/i-ms75/NetflixGpt"),
                Line.blank(),
                Line.heading("FastAPI Migration POC"),
                Line.text("Replaced MuleSoft with FastAPI + Redis caching + Amazon SQS."),
                Line.muted("  (private repo)")
        );
    }
}
