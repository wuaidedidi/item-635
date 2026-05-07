package com.sports.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 单容器部署时的前端路由兜底。
 */
@Controller
public class SpaForwardController {

    @GetMapping({"/login", "/exercises", "/goals", "/stats", "/profile"})
    public String forwardToIndex() {
        return "forward:/index.html";
    }
}
