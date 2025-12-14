package com.whatevervalue.parsingcsv.mvvm;

public class RealTimeData {
    private int rpm;
    private int speed;
    private int coolantTemp;
    private double voltage;

    public RealTimeData(int rpm, int speed, int coolantTemp, double voltage) {
        this.rpm = rpm;
        this.speed = speed;
        this.coolantTemp = coolantTemp;
        this.voltage = voltage;
    }

    public int getRpm() {
        return rpm;
    }

    public int getSpeed() {
        return speed;
    }

    public int getCoolantTemp() {
        return coolantTemp;
    }

    public double getVoltage() {
        return voltage;
    }
}
