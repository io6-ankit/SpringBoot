package com.example.CityDetails.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CityCheck {
    @GetMapping("/ok")
   public String City(){
       return "Ok";
   }
}
