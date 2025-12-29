package org.example;

import org.junit.Test;

import static org.junit.Assert.*;

public class QuadraticRootFinderTests
{
    @Test
    public void test_1(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(1,0,-1);

        QuadraticRootFinder finder = new QuadraticRootFinder(qt1);
        assertEquals(1, finder.getLargerRoot(),0.0001);
    }

    @Test
    public void test_2(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(1,0,1);

        QuadraticRootFinder finder = new QuadraticRootFinder(qt1);
        assertThrows(IllegalArgumentException.class, finder::getLargerRoot);
    }

    @Test
    public void test_3(){
        QuadraticTrinomial qt1 = new QuadraticTrinomial(4,-4,1);

        QuadraticRootFinder finder = new QuadraticRootFinder(qt1);
        assertEquals(0.5, finder.getLargerRoot(),0.0001);
    }

    @Test
    public void test_4(){
        assertThrows(IllegalArgumentException.class, () -> new QuadraticRootFinder(null));
    }
}
