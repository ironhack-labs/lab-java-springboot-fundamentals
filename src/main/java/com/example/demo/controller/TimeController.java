package com.example.demo.controller;

import com.example.demo.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TimeController {
    private final TimeService service;

   public TimeController(TimeService service){
       this.service = service;
   }

   @GetMapping("/time")
    public String getTime(){
       return service.getCurrentTime();

       }
     @GetMapping("/date")
    public String getDate(){
         return service.getCurrentDate();

   }

   @GetMapping("/day")
    public String getDay(){
       return service.getCurrentDayOfWeek();
       
   }

   @GetMapping("/all")
    public Map<String, String> getAllTimeInfo(){
       Map<String, String> response = new HashMap<>();
       response.put("time", service.getCurrentTime());
       response.put("date", service.getCurrentDate());
       response.put("day", service.getCurrentDayOfWeek());
       return response;
   }

}
