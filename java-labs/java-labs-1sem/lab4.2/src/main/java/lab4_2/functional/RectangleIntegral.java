package lab4_2.functional;

import lab4_2.interfaces.IFunctionOnSegment;
import lab4_2.interfaces.IFunctional;

public class RectangleIntegral<T extends IFunctionOnSegment> implements IFunctional<T> {
    private final double a, b;
    private final int n;

    public RectangleIntegral(double a, double b, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("кол-во прямоугольников должно быть > 0");
        }
        this.a = Math.min(a, b);
        this.b = Math.max(a, b);
        this.n = n;
    }

    @Override
    public double evaluate(T func) {
        double funcLeft = func.getLeft();
        double funcRight = func.getRight();

        if (a < funcLeft || b > funcRight) {
            throw new IllegalArgumentException("вне области интегрирования");
        }

        double step = (b - a) / n;
        double Sum = 0;
        double xi;

        for(int i = 0; i < n; i++){
            xi = a + (i + 0.4)*step;
            Sum += func.evaluate(xi);
        }

        return Sum*step;
    }
}
