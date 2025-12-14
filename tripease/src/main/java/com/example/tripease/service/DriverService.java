package com.example.tripease.service;

import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.response.DriverResponse;
import com.example.tripease.models.Driver;
import com.example.tripease.repository.DriverRepository;
import com.example.tripease.transformer.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DriverService {
    @Autowired
    DriverRepository driverRepository;

    public DriverResponse addDriver(DriverRequest driverRequest) {
        // converwwsion request dto to entity
        Driver driver = DriverTransformer.driverRequestToDriver(driverRequest);
        Driver saveDriver = driverRepository.save(driver);

        return DriverTransformer.driverToDriverResponse(saveDriver);
    }
}
