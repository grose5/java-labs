package org.example;

public class QuadraticTrinomial
{
    private final double a,b,c;

    public QuadraticTrinomial(double a, double b, double c){
        if(a==0){
            throw new IllegalArgumentException("'a' не может быть равен 0");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double[] solve(){
        double D = b*b - 4 * a * c;
        if(D<0){
            return new double[0];
        }
        else if(D == 0){
            return new double[]{-b / (2*a)};
        }
        else{
            double x1 = (-b - Math.sqrt(D))/ (2*a);
            double x2 = (-b + Math.sqrt(D))/ (2*a);
            return new double[]{x1,x2};
        }
    }
}
