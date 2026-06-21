package com.sudodev.portfolio.terminal.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One line of terminal output.
 *
 * <p>{@code type} is a <em>semantic</em> role (text, muted, heading, link, ...) that
 * the frontend maps to a colour — the payload never carries styling itself. {@code href}
 * is populated only for {@code link} lines and is omitted from JSON otherwise.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Line(String type, String text, String href) {

    public static Line text(String text)    { return new Line("text", text, null); }
    public static Line muted(String text)   { return new Line("muted", text, null); }
    public static Line success(String text) { return new Line("success", text, null); }
    public static Line error(String text)   { return new Line("error", text, null); }
    public static Line heading(String text) { return new Line("heading", text, null); }
    public static Line link(String text, String href) { return new Line("link", text, href); }
    public static Line blank() { return new Line("text", "", null); }
}
