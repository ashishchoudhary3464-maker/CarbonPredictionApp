package com.prediction.carbon.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class EnergyUsageEntity {
    private double electricityConsumed;
    private double petrolConsumed;
    private double wastage;
    private double calculateCarbon;
    private double predictedCarbon;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    public double getElectricityConsumed() {
        return electricityConsumed;
    }

    public void setElectricityConsumed(double electricityConsumed) {
        this.electricityConsumed = electricityConsumed;
    }

    public double getPetrolConsumed() {
        return petrolConsumed;
    }

    public void setPetrolConsumed(double petrolConsumed) {
        this.petrolConsumed = petrolConsumed;
    }

    public double getWastage() {
        return wastage;
    }

    public void setWastage(double wastage) {
        this.wastage = wastage;
    }

    public double getPredictedCarbon() {
        return predictedCarbon;
    }

    public void setPredictedCarbon(double predictedCarbon) {
        this.predictedCarbon = predictedCarbon;
    }

    public double getCalculateCarbon() {
        return calculateCarbon;
    }

    public void setCalculateCarbon(double calculateCarbon) {
        this.calculateCarbon = calculateCarbon;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
