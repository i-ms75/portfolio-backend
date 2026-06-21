package com.sudodev.portfolio.userinfo;

import java.util.Map;

/**
 * Visitor info collected in the browser.
 *
 * @param location the geolocation API result (shape driven by the external API)
 * @param ip       the visitor's public IP (from the client-side IP lookup)
 */
public record UserInfoRequest(Map<String, Object> location, String ip) {}
