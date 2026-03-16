package com.prediction.carbon.controller;

import com.prediction.carbon.service.MLcommunicateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MLController {
    @Autowired
    MLcommunicateService mLcommunicateService;
    @GetMapping("/carbon")
    public void getCarbon(@RequestParam double electricity){
        mLcommunicateService.callUrl(electricity);
    }
}
