package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ResumeCommand implements TerminalCommand {

    private final String resumeUrl;

    public ResumeCommand(@Value("${RESUME_URL:}") String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    @Override
    public String name() { return "resume"; }

    @Override
    public String description() { return "grab my résumé"; }

    @Override
    public List<Line> execute(List<String> args) {
        if (resumeUrl == null || resumeUrl.isBlank()) {
            return List.of(
                    Line.muted("Résumé isn't published here yet."),
                    Line.text("Email me and I'll send it over:"),
                    Line.link("mkush575@gmail.com", "mailto:mkush575@gmail.com")
            );
        }
        return List.of(Line.link("→ Download résumé", resumeUrl));
    }
}
