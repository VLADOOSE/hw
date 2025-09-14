package org.openjfx.step9_Test.topic1_Junit.task1_DivisionCalculator;

public class DivisionCalculator {
    public static double divide(int a, int b) {
        return (double) a / b;//баг в том что нет приведения к double, даём int а возвращаем целое число
        // даже когда должна быть дробь, добавил (double)
    }
}
