package com.pluralsight;

public class House extends Asset {
    //properties that belong to house
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double OriginalCost, String address, int condition, int squareFoot, int lotSize){
        //calling asset constructor
        super(description, dateAcquired, originalCost);

        //initialize house properties
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;

    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    @Override//get value to calculate house according to condition
    public double getValue() {
        double valuePerSqFt;
        switch (condition){
            case 1: valuePerSqFt = 180.00; break; //
            case 2: valuePerSqFt = 130.00; break; //good
            case 3: valuePerSqFt = 90.00; break; //fair
            default: valuePerSqFt = 80.00; break; //poor
        }
        //value = (sq footage * valuepersqft) + (lotsize * 0.25);
        return (squareFoot * valuePerSqFt) + (lotSize * 0.25);
    }
}

