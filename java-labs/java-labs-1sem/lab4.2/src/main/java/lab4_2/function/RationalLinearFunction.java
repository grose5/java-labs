package lab4_2.function;

import lab4_2.interfaces.IFunctionOnSegment;

public class RationalLinearFunction implements IFunctionOnSegment {
    private final double A, B, C, D;
    private final double left, right;

    public RationalLinearFunction(double A, double B, double C, double D, double left, double right) {
        if (left > right) {
            throw new IllegalArgumentException("left > right" + left + ">" + right);
        }
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
        this.left = left;
        this.right = right;
    }

    public double getA() {
        return A;
    }

    public double getB() {
        return B;
    }

    public double getC() {
        return C;
    }

    public double getD() {
        return D;
    }

    @Override
    public double evaluate(double x) {
        if (x < getLeft() || x > getRight()) {
            throw new IllegalArgumentException("икс за границей промежутка");
        } else if (C * x + D == 0) {
            throw new IllegalArgumentException("знаменатель равен 0");
        }
        return (A * x + B) / (C * x + D);
    }

    @Override
    public double getLeft() {
        return left;
    }

    @Override
    public double getRight() {
        return right;
    }
}
