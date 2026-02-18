package com.assignment.calculator.service;

import com.assignment.calculator.model.Vehicle;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.Map;
// DEEPAK
// use only used imports.
// removed .*

@Service
public class CongestionTaxCalculatorService {
// DEEPAK
//    private static final Map<String, Integer> TOLL_FREE_VEHICLES = new HashMap<>();
//
//    static {
//        TOLL_FREE_VEHICLES.put("Motorcycle", 0);
//        //tollFreeVehicles.put("Tractor", 1);
//        // tractor is not in the list, it is busses as per assignment document.
//        TOLL_FREE_VEHICLES.put("Busses", 1);
//        TOLL_FREE_VEHICLES.put("Emergency", 2);
//        TOLL_FREE_VEHICLES.put("Diplomat", 3);
//        TOLL_FREE_VEHICLES.put("Foreign", 4);
//        TOLL_FREE_VEHICLES.put("Military", 5);
//    }

    private static final Map<String, Integer> TOLL_FREE_VEHICLES =
            Map.ofEntries(
                    Map.entry("Motorcycle", 0),
                    // DEEPAK
                   //tollFreeVehicles.put("Tractor", 1);
                   // tractor is not in the list, it is busses as per assignment document.
                    Map.entry("Busses", 1),
                    Map.entry("Emergency", 2),
                    Map.entry("Diplomat", 3),
                    Map.entry("Foreign", 4),
                    Map.entry("Military", 5)
            );


    public int getTax(Vehicle vehicle, Date[] dates) {
        int totalFee = 0;
        Date intervalStart = dates[0];
        int tempFee = GetTollFee(intervalStart, vehicle);
        // DEEPAK
        //for (int i = 0; i < dates.length; i++) {
        for (Date date : dates) {
            int nextFee = GetTollFee(date, vehicle);

            // DEEPAK
            // moved above.
            // int tempFee = GetTollFee(intervalStart, vehicle);

            // DEEPAK
            // We can use Duration instead of manual calculation
            long diffInMillies = date.getTime() - intervalStart.getTime();
            long minutes = diffInMillies / 1000 / 60;

            if (minutes <= 60) {
                if (totalFee > 0) totalFee -= tempFee;
                if (nextFee >= tempFee) tempFee = nextFee;
                totalFee += tempFee;
            } else {
                totalFee += nextFee;
            }
        }

        if (totalFee > 60) totalFee = 60;
        return totalFee;
    }

    private boolean IsTollFreeVehicle(Vehicle vehicle) {
        if (vehicle == null) return false;
        String vehicleType = vehicle.getVehicleType();
        return TOLL_FREE_VEHICLES.containsKey(vehicleType);
    }

    public int GetTollFee(Date date, Vehicle vehicle) {
        if (IsTollFreeDate(date) || IsTollFreeVehicle(vehicle)) return 0;

        int hour = date.getHours();
        int minute = date.getMinutes();

        if (hour == 6 && minute >= 0 && minute <= 29) return 8;       // first minute can be removed
        else if (hour == 6 && minute >= 30 && minute <= 59) return 13; // both minute can be removed
        else if (hour == 7 && minute >= 0 && minute <= 59) return 18;  // both minute can be removed
        else if (hour == 8 && minute >= 0 && minute <= 29) return 13; // first minute can be removed

            // DEEPAK
        // here is the bug.
        else if ((hour > 8 || (hour == 8 && minute >= 30)) && hour < 15) return 8;  // minute can be removed
        //else if (hour >= 8 && hour <= 14 && minute >= 30 && minute <= 59) return 8;

            // DEEPAK
        // here is the bug.
//        else if (hour == 15 && minute >= 0 && minute <= 29) return 13;
//        else if (hour == 15 && minute >= 0 || hour == 16 && minute <= 59) return 18;

        else if (hour == 15 && minute <= 29) return 13;
        else if ((hour == 15 && minute >= 30) || hour == 16) return 18;   // can remove minute from here.

//      else if hour == 16 return 18; // added in the above condition.
        else if (hour == 17 && minute >= 0 && minute <= 59) return 13;  // minutes can be removed.
        else if (hour == 18 && minute >= 0 && minute <= 29) return 8;   // minutes can be removed.
        else return 0;
    }

    private Boolean IsTollFreeDate(Date date) {
        // DEEPAK
        // getDay, getYear are deprecated , so can use localDate instead.

        int day = date.getDay() + 1;
        if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) return true;

        int year = date.getYear();
        int month = date.getMonth() + 1;
        // DEEPAK
        // move above
        // int day = date.getDay() + 1;
        int dayOfMonth = date.getDate();
        // DEEPAK
        // move above
        // if (day == Calendar.SATURDAY || day == Calendar.SUNDAY) return true;

        // DEEPAK
        // can be convert to static fields and should use here.
        if (year == 2013) {
            if ((month == 1 && dayOfMonth == 1) || (month == 3 && (dayOfMonth == 28 || dayOfMonth == 29)) ||
                    (month == 4 && (dayOfMonth == 1 || dayOfMonth == 30)) ||
                    (month == 5 && (dayOfMonth == 1 || dayOfMonth == 8 || dayOfMonth == 9)) ||
                    (month == 6 && (dayOfMonth == 5 || dayOfMonth == 6 || dayOfMonth == 21)) ||
                    (month == 7) ||
                    (month == 11 && dayOfMonth == 1) ||
                    (month == 12 && (dayOfMonth == 24 || dayOfMonth == 25 || dayOfMonth == 26 || dayOfMonth == 31))) {
                return true;
            }
        }
        return false;
    }
}