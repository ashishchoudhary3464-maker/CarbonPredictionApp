package com.prediction.carbon.controller;
import com.prediction.carbon.entity.EnergyUsageEntity;
import com.prediction.carbon.repository.EnergyUsageRepository;
import com.prediction.carbon.service.EnergyUsageService;
import com.prediction.carbon.service.MLcommunicateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
//@RequestMapping("/carbon")
public class UIController {
    @Autowired
    private EnergyUsageService energyUsageService;

    @Autowired
    private EnergyUsageRepository repo;
    @Autowired
    MLcommunicateService mLcommunicateService;
    @PostMapping("/Data")
    public String EnergyUsageEntity1(@ModelAttribute EnergyUsageEntity energyUsageEntity,Model model){
        EnergyUsageEntity entity = new EnergyUsageEntity();
      double predictedCarbon=  mLcommunicateService.callUrl(energyUsageEntity.getElectricityConsumed());
       double calculateCarbon= energyUsageService.calculate(energyUsageEntity.getElectricityConsumed(), energyUsageEntity.getPetrolConsumed(), energyUsageEntity.getWastage());
        entity.setElectricityConsumed(energyUsageEntity.getElectricityConsumed());
        entity.setPetrolConsumed(energyUsageEntity.getPetrolConsumed());
        entity.setWastage(energyUsageEntity.getWastage());
        entity.setPredictedCarbon(predictedCarbon);
        entity.setCalculateCarbon(calculateCarbon);

        repo.save(entity);
        model.addAttribute("energy",entity);
        return "Calculate";
    }
    @GetMapping("/")
    public String view(Model model){
        model.addAttribute("energy", new EnergyUsageEntity());

        return"home";
    }
}





