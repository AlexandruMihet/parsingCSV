package com.whatevervalue.parsingcsv.mvvm;

import java.util.ArrayList;
import java.util.List;

public class DiagnosticRepository {

    public List<DiagnosticCode> getDiagnosticCodes(String carId) {
        List<DiagnosticCode> codes = new ArrayList<>();

        // Simulating data based on car IDs or random logic
        if ("car1".equals(carId)) {
            codes.add(new DiagnosticCode("P0300", "Random/Multiple Cylinder Misfire Detected", "High"));
            codes.add(new DiagnosticCode("P0171", "System Too Lean (Bank 1)", "Medium"));
        } else if ("car2".equals(carId)) {
            codes.add(new DiagnosticCode("P0420", "Catalyst System Efficiency Below Threshold", "Low"));
        } else {
            // No codes for others, healthy car
        }

        return codes;
    }

    public String getMaintenanceStatus(String carId) {
        if ("car1".equals(carId)) {
            return "Service Due: Oil Change, Tire Rotation";
        } else if ("car2".equals(carId)) {
            return "check Engine Light On - Inspect Immediately";
        } else {
            return "All Systems Green. Next Service in 5000km.";
        }
    }
}
