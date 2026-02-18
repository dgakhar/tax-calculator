package com.assignment.calculator.service;

import com.assignment.calculator.model.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CongestionTaxCalculatorServiceTest {

    private CongestionTaxCalculatorService service;
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @BeforeEach
    void setUp() {
        service = new CongestionTaxCalculatorService();
    }

    private Date d(String s) {
        try {
            return sdf.parse(s);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }


    @Test
    void carTaxBetween7to8() {
        Vehicle car = () -> "Car";
        Date[] dates = new Date[] {
                d("2013-02-05 07:10:00")
        };

        int total = service.getTax(car, dates);
        assertThat(total).isEqualTo(18);
    }



    @Test
    void toolFreeTestForEmergencyVehicle() {
        // should be zero..
        Vehicle motorcycle = () -> "Emergency";
        Date[] dates = new Date[] {
                d("2013-02-05 07:10:00"),
                d("2013-02-05 15:40:00")
        };

        int total = service.getTax(motorcycle, dates);
        assertThat(total).isEqualTo(0);
    }



    @Test
    void multipleTripWithDifferentInterval() {
        Vehicle car = () -> "Car";
        // 06:20 = 8
        // 7:30 = 18
        // total should be 26
        Date[] dates = new Date[] {
                d("2013-02-05 06:20:00"),
                d("2013-02-05 07:30:00")
        };

        int total = service.getTax(car, dates);

        assertThat(total).isEqualTo(26);
    }





}
