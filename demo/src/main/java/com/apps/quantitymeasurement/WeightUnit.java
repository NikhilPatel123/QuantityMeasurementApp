package com.apps.quantitymeasurement;

public class WeightUnit 
{

    public static final WeightUnit KILOGRAM = null;
    public static final WeightUnit GRAM = null;

    GRAM(1.0),
    KILOGRAM(1000.0),
    POUND(453.592),
    OUNCE(28.3495);

    //Conversion factor TO base unit (GRAM)
    private final double toBaseFactor;

    WeightUnit(double toBaseFactor)
    {
        this.toBaseFactor=toBaseFactor;
    }

    //convert given vaue to base unit(GRAM)
    public double toBase(double value)
    {
        return value *toBaseFactor;
    }

    //Convert base unit (GRAM) value to this unit
    public double fromBase(double baseValue)
    {
        return baseValue / toBaseFactor;
    }
    
}
