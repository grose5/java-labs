package lab4_2.functional;

import lab4_2.interfaces.IFunctionOnSegment;
import lab4_2.interfaces.IFunctional;

public class ThreePointSum<T extends IFunctionOnSegment> implements IFunctional<T> {

    @Override
    public double evaluate(T func) {
        double left = func.getLeft();
        double right = func.getRight();
        double mid = (left + right) / 2;

        double valA = func.evaluate(left);
        double valB = func.evaluate(right);
        double valMid = func.evaluate(mid);

        return valA + valB + valMid;
    }
}
