package com.prediction.carbon.repository;

import com.prediction.carbon.entity.EnergyUsageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface EnergyUsageRepository extends JpaRepository<EnergyUsageEntity,Long> {
}
