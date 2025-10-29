package com.pluralsight;

public class Vehicle extends Assest {
    private final int odometer;
    protected String makeModel;
    protected int year;
    protected odometer;


    public Vehicle(String makeModel, int year, int odometer) {
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }
}

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

public double getValue() {
    int currentYear = 2025;
    int Carage = currentYear - this.year;
    double value = getOriginalCost();

    if(Carage <=3) {
        value -= value * (0.03 * Carage);
    }else if (Carage <=6){
        value -= value * (0.06 * Carage);
    }else if (Carage <= 10){
        value -= value * (0.08 * Carage);
    }else {
        value = 1000.00;
    }
    if (odometer > 10000 && !(makeModel.contains("Honda") || makeModel.contains("Toyota"))) {
        value *= 0.75; // reduce by 25%)


}
