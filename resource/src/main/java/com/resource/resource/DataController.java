package com.resource.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataController {

    @GetMapping("/data")

    public String greet(){
        return  "nikal laude"; 
    }
}
