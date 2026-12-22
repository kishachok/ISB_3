package ru.edu.pr11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class BonusCalculatorTest {
    private final BonusCalculator calc = new BonusCalculator();
    double bonus(double salary, double kpi, int rating, int years) {
        return calc.calculate(new EmployeePerformance(salary,kpi,rating,years));
    }
    @ParameterizedTest
    @CsvSource({"79.99,5000","80,15000","80.01,15000"})
    void boundaryAtEightyPercent(double kpi,double expected) {
        assertEquals(expected,bonus(100000,kpi,4,2),0.001);
    }
    @Test void negativeSalaryMustBeRejected() {
        assertThrows(IllegalArgumentException.class,()->bonus(-1,80,4,1));
    }
    @Test void negativeKpi() {
        assertThrows(IllegalArgumentException.class,()->bonus(100,-1,4,1));
    }
    @Test void negativeYears() {
        assertThrows(IllegalArgumentException.class,()->bonus(100,80,4,-1));
    }
    @Test void ratingLow() {
        assertThrows(IllegalArgumentException.class,()->bonus(100,80,-1,1));
    }
    @Test void ratingHigh() {
        assertThrows(IllegalArgumentException.class,()->bonus(100,80,6,1));
    }
    @Test void invalidNumber() {
        assertThrows(IllegalArgumentException.class,()->bonus(100,Double.NaN,4,1));
    }
    @Test void missingRecord() {
        assertThrows(IllegalArgumentException.class,()->calc.calculate(null));
    }
    @Test void zeroSalary() { assertEquals(0,bonus(0,0,1,0)); }
    @Test void fiveYears() { assertEquals(5000,bonus(100000,0,4,5),0.001); }
    @Test void sixYears() { assertEquals(7000,bonus(100000,0,4,6),0.001); }
    @Test void topRating() { assertEquals(20000,bonus(100000,95,5,0),0.001); }
    @Test void combined() { assertEquals(22000,bonus(100000,95,5,6),0.001); }
    @Test void atLimit() { assertEquals(35000,bonus(700000,70,2,1),0.001); }
    @Test void overLimit() { assertEquals(35000,bonus(800000,70,2,1),0.001); }
}
