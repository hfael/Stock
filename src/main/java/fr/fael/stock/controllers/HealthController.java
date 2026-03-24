package fr.fael.stock.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import fr.fael.stock.utils.Functions;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health(HttpServletRequest request) { 
    	String ipAdress = request.getRemoteAddr();
    	Functions.logRecieveCall(ipAdress, "health");
        return "OK";
    }
}