package org.example;

public class QuadraticRootFinder
{
    private final QuadraticTrinomial qt;

    public QuadraticRootFinder(QuadraticTrinomial qt){
        if (qt == null){
            throw new IllegalArgumentException("qt не может быть null");
        }
        this.qt = qt;
    }

    public double getLargerRoot(){
        double[] roots =  qt.solve();

        if(roots.length == 0){
            throw new IllegalArgumentException("нет вещественных корней");
        }
        if(roots.length == 1){
            return roots[0];
        }

        return Math.max(roots[0], roots[1]);
    }
}
