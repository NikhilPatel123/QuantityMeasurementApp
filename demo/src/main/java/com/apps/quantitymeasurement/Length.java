package com.apps.quantitymeasurement;

public class Length {
    private final double value;
    private final LengthUnit unit;
    private static final double EPSILON = 0.0001;  // Tolerance for floating-point comparison

   

    // Constructor
    public Length(double value, LengthUnit unit)
    {
        if((Double.isNaN(value)) || (Double.isInfinite(value)))
        {
            throw new IllegalArgumentException("Invalid numeric value");
        }
        if(unit == null)
        {
            throw new IllegalArgumentException("Length unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    //convet to base unit inches
    double convertToBaseUnit()
    {
        return this.unit.convertToBaseUnit(this.value);
    }

    //round to 4 decimal places
    private static double round (double value)
    {
        return Math.round(value * 10000.0) / 10000.0;
    }


    //Equality comparison method

    public boolean compare(Length thatLength)
    {
        if(thatLength == null)
        {
            throw new IllegalArgumentException("Cannot compare with null Length");
        }
        return Math.abs(this.convertToBaseUnit() - thatLength.convertToBaseUnit()) < EPSILON;
    }

    //Method to convert Length to another unit
    public Length convertTo(LengthUnit targetUnit)
    {
        if(targetUnit == null)
        {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double valueInBaseUnit = this.convertToBaseUnit();
        double convertedValue = valueInBaseUnit / targetUnit.getConversionFactor();
        return new Length(round(convertedValue), targetUnit);
    }


    //Method to add two Lengths and return the result in a unit of first Length
    public Length add(Length thatLength)
    {
        if(thatLength == null)
        {
            throw new IllegalArgumentException("Cannot add null Length");
        }
        double valueInBaseUnit = this.convertToBaseUnit() + thatLength.convertToBaseUnit();
        double convertedValue = valueInBaseUnit / this.unit.getConversionFactor();
        return new Length(round(convertedValue), this.unit);
    }

    //UC7 - Method to add two Lengths and return the result in a specified target unit
    public Length add(Length thatLength, LengthUnit targetUnit)
    {
        if(thatLength == null)
        {
            throw new IllegalArgumentException("Cannot add null Length");
        }
        if(targetUnit == null)
        {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double valueInBaseUnit = this.convertToBaseUnit() + thatLength.convertToBaseUnit();
        double convertedValue = valueInBaseUnit / targetUnit.getConversionFactor();
        return new Length(round(convertedValue), targetUnit);
    }

    //Convert from base unit to target unit
    public Length convertToTargetUnit(double lengthInInches,LengthUnit targetUnit)
    {
        if(targetUnit == null)
        {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue = lengthInInches / targetUnit.getConversionFactor();
        return new Length(round(convertedValue), targetUnit);
    }



    //overriding equals method
    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;

        if(obj == null || getClass() != obj.getClass())
            return false;

        Length other = (Length) obj;

        return Math.abs(this.convertToBaseUnit() - other.convertToBaseUnit()) < EPSILON;
    }


    @Override
    public int hashCode()
    {
        return Double.hashCode(this.convertToBaseUnit());
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit.name());
    }

    public double getValue() {
        return value;
    }
    public LengthUnit getUnit() {
        return unit;
    }

    //standalone testing
    public static void main(String[] args) {
        
    }
}   