package lab4_2.function;

import lab4_2.interfaces.IFunctionOnSegment;

public class ExponentialFunction implements IFunctionOnSegment {
    private final double A, B;
    private final double left, right;

    public ExponentialFunction(double A, double B, double left, double right) {
        if (left > right) {
            throw new IllegalArgumentException("left > right" + left + ">" + right);
        }
        this.A = A;
        this.B = B;
        this.left = left;
        this.right = right;
    }

    public double getA() {
        return A;
    }

    public double getB() {
        return B;
    }

    @Override
    public double evaluate(double x) {
        if (x < getLeft() || x > getRight()) {
            throw new IllegalArgumentException("икс за границей промежутка");
        }
        return A * Math.exp(x) + B;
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
