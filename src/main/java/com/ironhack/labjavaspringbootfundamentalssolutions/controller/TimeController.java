package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService){
        this.timeService = timeService;
    }
    //Methods
    @GetMapping("/time")
    public String getCurrentTime(){
        return timeService.getCurrentTime();
    }

    @GetMapping("/date")
    public String getCurrentDate(){
        return timeService.getCurrentDate();
    }

    @GetMapping("/day")
    public String getCurrentDay(){
        return timeService.getCurrentDay();
    }

    @GetMapping("/all")
    public String getCurrentAll(){
        return timeService.getCurrentAll();
    }



}
