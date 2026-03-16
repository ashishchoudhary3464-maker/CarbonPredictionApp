package com.prediction.carbon.service;

import com.prediction.carbon.entity.EnergyUsageEntity;
import org.springframework.stereotype.Service;

@Service
public class EnergyUsageService {

    public double calculate(double electricity,double petrol,double wastage){

        double ele= electricity*.92;
        double pet= petrol*.52;
        double wast= wastage*.10;
        return ele+pet+wast;
    }
}


