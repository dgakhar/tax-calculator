package com.assignment.calculator.controller;

import com.assignment.calculator.exception.VehicleNotFoundException;
import com.assignment.calculator.model.Vehicle;
import com.assignment.calculator.service.CongestionTaxCalculatorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@RestController
public class TaxController {

    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private final CongestionTaxCalculatorService taxService;

    public TaxController(CongestionTaxCalculatorService taxService) {
        this.taxService = taxService;
    }

    @PostMapping("/tax/calculate")
    public int calculateTax(@RequestBody Payload request) throws Exception {
        if(request.getVehicleType() == null) throw new VehicleNotFoundException("Vehicle Not found in the request.");

        Vehicle vehicle = request::getVehicleType;
        Date[] dates = request.getDates().stream()
                .map(d -> {
                    try {
                        return SDF.parse(d);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .toArray(Date[]::new);

        return taxService.getTax(vehicle, dates);
    }
}

class Payload {
    private String vehicleType;
    private List<String> dates;

    public String getVehicleType() {
        return vehicleType;
    }

    public List<String> getDates() {
        return dates;
    }
}
