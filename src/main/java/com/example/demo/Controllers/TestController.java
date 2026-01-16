package com.example.demo.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Utils.AskAi;

@RestController
@CrossOrigin("*")
@RequestMapping("/test/api")
public class TestController {

    @Autowired
    private AskAi askAi;

    @GetMapping("/data")
    public String getData(@RequestParam String query) {

        return askAi.ask(query);
    }

    
}
