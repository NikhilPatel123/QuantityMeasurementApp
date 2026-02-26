package com.apps.quantitymeasurement;
import org.junit.Test;

public class QuantityMeasurementAppTest {

    @Test
    public void WeightUnit()
    {
        Weight w1=new Weight(1.0,WeightUnit.KILOGRAM);
        Weight w2=new Weight(1.0,WeightUnit.GRAM);

        System.out.println("Equality:");
        System.out.println(w1.equals(w2));

        System.out.println("\nConversion:");
        System.out.println(w1.convertTo(WeightUnit.GRAM));

        System.out.println("\nAddition:");
        System.out.println(w1.add(w2));

        System.out.println("\nAddition with target");
        System.out.println(w1.add(w2, WeightUnit.GRAM));
    }

}