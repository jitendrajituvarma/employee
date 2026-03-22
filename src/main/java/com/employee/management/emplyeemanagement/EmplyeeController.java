package com.employee.management.emplyeemanagement;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class EmplyeeController {
  
    @GetMapping("/emplyee")
    public String getMethodName() {
        return "Jitendra";
    }
    
}
