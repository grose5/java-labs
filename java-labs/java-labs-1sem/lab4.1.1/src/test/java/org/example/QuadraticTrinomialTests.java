package org.example;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class QuadraticTrinomialTests{

    @Test
    public void test_1(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(1,-5,6);
        double[] res = qt1.solve();
        assertArrayEquals(new double[]{2.0,3.0}, res, 0.0001);
    }

    @Test
    public void test_2(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(1,-4,4);
        double[] res = qt1.solve();
        assertArrayEquals(new double[]{2.0}, res, 0.0001);
    }

    @Test
    public void test_3(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(1,0,1);
        double[] res = qt1.solve();
        assertEquals(0, res.length);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_4(){
        new QuadraticTrinomial(0,2,3);
    }
}
