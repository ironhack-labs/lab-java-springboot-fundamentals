package com.workshop.week4lab.controllers;

import com.workshop.week4lab.services.TimeService;
import com.workshop.week4lab.services.WeatherService;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
public class TimeController {
    private TimeService service;

    public TimeController (TimeService timeService){
        this.service=timeService;
    }
    @GetMapping("/time")
    public String time() {
        return this.service.getTime();
    }
    @GetMapping("/date")
    public String date() {
        return this.service.getDate();
    }
    @GetMapping("/day")
    public String day() {
        return this.service.getWeekDay();
    }
    @GetMapping("/all")
    public String all(){
        String time = this.service.getTime();
        String date = this.service.getDate();
        String day = this.service.getWeekDay();
        return "now is " + time + "."+"date is "+ date +"," + "day of the week is "+ day +".";
    }
}
