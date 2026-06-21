package com.sudodev.portfolio.terminal;

import com.sudodev.portfolio.terminal.dto.TerminalRequest;
import com.sudodev.portfolio.terminal.dto.TerminalResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/terminal")
public class TerminalController {

    private final TerminalService service;

    public TerminalController(TerminalService service) {
        this.service = service;
    }

    @PostMapping
    public TerminalResponse run(@Valid @RequestBody TerminalRequest request) {
        return service.run(request.command());
    }
}
