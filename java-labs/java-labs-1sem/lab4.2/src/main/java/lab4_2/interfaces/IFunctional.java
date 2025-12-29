package lab4_2.interfaces;

public interface IFunctional<T extends IFunctionOnSegment> {
    double evaluate(T function);
}
