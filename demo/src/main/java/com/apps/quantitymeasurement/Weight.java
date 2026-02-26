package com.apps.quantitymeasurement;
import java.util.Objects;

public final class Weight 
{
    private static final double EPSILON=0.0;
    private final double value;
    private final WeightUnit unit;

    public Weight(double value, WeightUnit unit)
    {
        if(unit==null)
        {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if(value<0)
        {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        this.value=value;
        this.unit=unit;
    }

    public double getValue()
    {
        return value;
    }

    public WeightUnit getUnit()
    {
        return unit;
    }

    private double toBase()
    {
        return unit.toBase(value);
    }

    public Weight convertTo(WeightUnit targetUnit)
    {
        if(targetUnit==null)
        {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double baseValue = toBase();
        double converted = targetUnit.fromBase(baseValue);

        return new Weight(round(converted),targetUnit);
    }
    public Weight add(Weight that)
    {
        if(that == null)
        {
            throw new IllegalArgumentException("Weight cannot be null");
        }
        return addAndConvert(that,this.unit);
    }

    public Weight add(Weight that, WeightUnit targetUnit)
    {
        if(that == null || targetUnit == null)
        {
            throw new IllegalArgumentException("Arguments cannot be null");
        }

        return addAndConvert(that,targetUnit);

    }

    private Weight addAndConvert(Weight that, WeightUnit targetUnit)
    {
        double sumBase = this.toBase() + that.toBase();
        double converted = targetUnit.fromBase(sumBase);

        return new Weight(round(converted), targetUnit);
    }

    /* Equals(valuep-based) */
    @Override

    public boolean equals(Object obj)
    {
        if(this == obj) return false;
        if(!(obj instanceof Weight)) return false;

        Weight that= (Weight) obj;
        return Math.abs(this.toBase() - that.toBase()) < EPSILON;
    }

    /*Hase code */

    public int hashCode()
    {
        return Objects.hash(round(toBase()));
    }

    private double round(double value)
    {
        return Math.round(value * 100.0) /100.0;
    }

    @Override
    public String toString()
    {
        return "Quantity(" +value+ "," +unit+ ")";
    }
    

    
}

