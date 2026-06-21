//package com.sudodev.portfolio.controller;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.Map;
//
//@RestController
//public class Controller {
//
//    /**
//     * Receives visitor info collected in the browser (geolocation API result + client
//     * details) and records it. The payload shape is driven by the external API(s), so
//     * it's accepted loosely as a map for now.
//     */
//    @RestController
//    @RequestMapping("/api/user-info")
//    public static class UserInfoController {
//
//        private static final Logger log = LoggerFactory.getLogger(UserInfoController.class);
//
////        @PostMapping
////        public ResponseEntity<Void> getUserInfo(@RequestBody Map<String, Object> payload,
////                                                HttpServletRequest request) {
////            log.info("visitor info: ip={} payload={}", clientIp(request), payload);
////            return ResponseEntity.noContent().build();
//        }
//
//        /** Prefer the nginx-forwarded client IP, falling back to the socket address. */
////        private static String clientIp(HttpServletRequest request) {
////            String forwarded = request.getHeader("X-Forwarded-For");
////            if (forwarded != null && !forwarded.isBlank()) {
////                return forwarded.split(",")[0].trim();
////            }
////            return request.getRemoteAddr();
////        }
////    }
//}
