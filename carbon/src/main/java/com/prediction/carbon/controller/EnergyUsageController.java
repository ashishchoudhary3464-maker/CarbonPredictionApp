package com.prediction.carbon.controller;
import com.prediction.carbon.entity.EnergyUsageEntity;
import com.prediction.carbon.repository.EnergyUsageRepository;
import com.prediction.carbon.service.EnergyUsageService;
import com.prediction.carbon.service.MLcommunicateService;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carbon")
public class EnergyUsageController {
    @Autowired
    private EnergyUsageService energyUsageService;

    @Autowired
    private EnergyUsageRepository repo;
    @Autowired
    MLcommunicateService mLcommunicateService;
    @PostMapping("/data/test")
    public EnergyUsageEntity EnergyUsageEntity(@RequestBody EnergyUsageEntity energyUsageEntity){
        EnergyUsageEntity entity = new EnergyUsageEntity();
      double predictedCarbon=  mLcommunicateService.callUrl(energyUsageEntity.getElectricityConsumed());
       double calculateCarbon= energyUsageService.calculate(energyUsageEntity.getElectricityConsumed(), energyUsageEntity.getPetrolConsumed(), energyUsageEntity.getWastage());
        entity.setElectricityConsumed(energyUsageEntity.getElectricityConsumed());
        entity.setPetrolConsumed(energyUsageEntity.getPetrolConsumed());
        entity.setWastage(energyUsageEntity.getWastage());
        entity.setCalculateCarbon(calculateCarbon);
        entity.setPredictedCarbon(predictedCarbon);

        repo.save(entity);
        return  entity;
    }
}





