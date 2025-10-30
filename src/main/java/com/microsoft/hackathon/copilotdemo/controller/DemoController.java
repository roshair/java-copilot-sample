package com.microsoft.hackathon.copilotdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/* 
* Create a GET operation to return the value of a key passed as query parameter. 
* If the key is not passed, return "key not passed".
* If the key is passed, return "hello <key>".
* 
*/

@RestController
public class DemoController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "key", required = false) String key) {
        if (key == null) {
            return "key not passed";
        } else {
            return "hello " + key;
        }
    }
    
    @GetMapping("/diffdates")
    public String getDateDifference(@RequestParam String date1, @RequestParam String date2) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
            java.util.Date d1 = sdf.parse(date1);
            java.util.Date d2 = sdf.parse(date2);
            long diffMillis = Math.abs(d1.getTime() - d2.getTime());
            long diffDays = diffMillis / (1000 * 60 * 60 * 24);
            return String.valueOf(diffDays);
        } catch (Exception e) {
            return "Invalid date format. Please use dd-MM-yyyy.";
        }
    }
    
    @GetMapping("/validatespanishphone")
    public boolean validateSpanishPhone(@RequestParam String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }
        
        // Remove any spaces or hyphens for validation
        String cleanPhone = phoneNumber.replaceAll("[\\s-]", "");
        
        // Check if it matches the Spanish phone format: +34 followed by 9 digits starting with 6, 7, or 9
        return cleanPhone.matches("^\\+34[679]\\d{8}$");
    }
}
