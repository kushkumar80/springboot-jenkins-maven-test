package com.nit.springboot_jenkins_maven_test;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/test")
    public String test() {
        return "This is the testing of maven job";
    }
}
