package com.whatevervalue.parsingcsv;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ReadLiveData {
    InputStream is;

    public ReadLiveData(InputStream is) {
        this.is = is;
    }

    public List<LiveData> readCarLiveData() {

        List<LiveData> lista = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        try {
            String csvLine;
            reader.readLine();
            while ((csvLine = reader.readLine()) != null) {
                String[] linie = csvLine.split(",");

                // Detect if CSV has CARS_ID column (27 cols) or not (26 cols)
                int offset = (linie.length >= 27) ? 1 : 0;

                LiveData temp = new LiveData();

                // Parse with offset adjustment
                temp.setBarometric_pressure(parseIntSafe(linie[1 + offset]));
                temp.setEngine_coolant_temp(parseIntSafe(linie[2 + offset]));
                temp.setFuel_level(linie[3 + offset]);
                temp.setEngine_load(linie[4 + offset]);
                temp.setAmbient_air_temp(linie[5 + offset]);
                temp.setEngine_rpm(parseIntSafe(linie[6 + offset]));
                temp.setIntake_manifold_pressure(parseIntSafe(linie[7 + offset]));
                temp.setMaf(linie[8 + offset]);
                temp.setAir_intake_temp(parseIntSafe(linie[10 + offset]));
                temp.setFuel_pressure(linie[11 + offset]);
                temp.setSpeed(parseIntSafe(linie[12 + offset]));
                temp.setEngine_runtime(linie[15 + offset]);
                temp.setThrottle_pos(linie[16 + offset]);
                temp.setDtc_number(linie[17 + offset]);
                temp.setTrouble_codes(linie[18 + offset]);
                temp.setTiming_advance(linie[19 + offset]);
                temp.setEquiv_ratio(linie[20 + offset]);
                temp.setMinute(parseIntSafe(linie[21 + offset]));
                temp.setHour(parseIntSafe(linie[22 + offset]));
                temp.setDay(parseIntSafe(linie[23 + offset]));
                temp.setMonth(parseIntSafe(linie[24 + offset]));
                temp.setYear(parseIntSafe(linie[25 + offset]));

                lista.add(temp);

            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return lista;
    }

    private int parseIntSafe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
