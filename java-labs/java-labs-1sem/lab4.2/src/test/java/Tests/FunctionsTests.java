package Tests;

import lab4_2.function.ExponentialFunction;
import lab4_2.function.LinearFunction;
import lab4_2.function.RationalLinearFunction;
import lab4_2.function.SineFunction;
import lab4_2.functional.RectangleIntegral;
import lab4_2.functional.ThreePointSum;
import org.junit.Test;

import static org.junit.Assert.*;

public class FunctionsTests {
    @Test
    public void test_1_lin() {
        LinearFunction lf = new LinearFunction(2, 1, -1, 1);
        assertEquals(1, lf.evaluate(0), 0.0001);
        assertEquals(3, lf.evaluate(1), 0.0001);
        assertEquals(-1, lf.evaluate(-1), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_2_lin() {
        LinearFunction lf = new LinearFunction(2, 1, 0, 1);
        lf.evaluate(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_3_lin() {
        LinearFunction lf = new LinearFunction(2, 1, 0, 1);
        lf.evaluate(2);
    }

    @Test
    public void test_1_sine() {
        SineFunction sf = new SineFunction(2, 1, -10, 10);
        assertEquals(2, sf.evaluate(Math.PI / 2), 0.0001);
        assertEquals(0, sf.evaluate(0), 0.0001);
        assertEquals(-2, sf.evaluate(-Math.PI / 2), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_2_sine() {
        SineFunction sf = new SineFunction(2, 1, 0, Math.PI / 2);
        sf.evaluate(Math.PI);
    }

    @Test
    public void test_1_ration() {
        RationalLinearFunction rf = new RationalLinearFunction(1, 2, 1, 1, -10, 10);
        assertEquals(2, rf.evaluate(0), 0.0001);
        assertEquals(1.5, rf.evaluate(1), 0.0001);
    }

    @Test
    public void test_2_ration() {
        RationalLinearFunction rf = new RationalLinearFunction(0, 0, 1, 2, -10, 10);
        assertEquals(0, rf.evaluate(5), 0.0001);
        assertEquals(0, rf.evaluate(-5), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_3_ration() {
        RationalLinearFunction rf = new RationalLinearFunction(2, 3, 0, 0, -10, 10);
        rf.evaluate(2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_4_ration() {
        RationalLinearFunction rf = new RationalLinearFunction(1, 1, 1, 1, -1, 1);
        rf.evaluate(2);
        rf.evaluate(-2);
    }

    @Test
    public void test_1_exp() {
        ExponentialFunction ef = new ExponentialFunction(2, 1, -100, 100);
        assertEquals(3, ef.evaluate(0), 0.0001);
        assertEquals(2 * Math.exp(1) + 1, ef.evaluate(1), 0.0001);
    }

    @Test
    public void test_2_sum(){
        LinearFunction lf = new LinearFunction(2,0,0,2);
        ThreePointSum<LinearFunction> functional = new ThreePointSum<>();
        double res = functional.evaluate(lf);
        assertEquals(6, res, 0.0001);
    }

    @Test
    public void test_1_integral(){
        LinearFunction lf = new LinearFunction(2,0,0,2);
        RectangleIntegral<LinearFunction> integral = new RectangleIntegral<>(0,2, 100000);
        double res = integral.evaluate(lf);
        assertEquals(4, res, 0.0001);
    }

    @Test
    public void test_2_integral(){
        LinearFunction lf = new LinearFunction(0,2,0,2);
        RectangleIntegral<LinearFunction> integral = new RectangleIntegral<>(0,2, 1000);
        double res = integral.evaluate(lf);
        assertEquals(4, res, 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_3_integral() {
        new RectangleIntegral<>(0, 1, -5);
    }
}
