package com.sudodev.portfolio.terminal.commands;

import com.sudodev.portfolio.terminal.TerminalCommand;
import com.sudodev.portfolio.terminal.dto.Line;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContactCommand implements TerminalCommand {

    @Override
    public String name() { return "contact"; }

    @Override
    public String description() { return "get in touch"; }

    @Override
    public List<Line> execute(List<String> args) {
        return List.of(
                Line.text("Let's connect:"),
                Line.link("mkush575@gmail.com", "mailto:mkush575@gmail.com"),
                Line.muted("…or open the contact.css tab to send a message.")
        );
    }
}
