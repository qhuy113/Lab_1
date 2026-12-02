import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderCalculatorTest2 {

    private final OrderCalculator calculator = new OrderCalculator();

    // --- GIẢI QUYẾT ISSUE #1: STATEMENT COVERAGE ---

    @Test
    void testEmptyPrices_StatementCoverage() {
        assertEquals(0.0, calculator.calculateTotal(new double[]{}, false), 0.001);
    }

    @Test
    void testValidPricesWithVip_StatementCoverage() {
        double[] prices = {100.0, 200.0};
        assertEquals(270.0, calculator.calculateTotal(prices, true), 0.001);
    }

    // --- GIẢI QUYẾT ISSUE #2: PATH COVERAGE ---

    @Test
    void testNullPrices_PathCoverage() {
        assertEquals(0.0, calculator.calculateTotal(null, true), 0.001);
    }

    @Test
    void testNegativePricesWithoutVip_PathCoverage() {
        double[] prices = {-10.0, 0.0};
        assertEquals(0.0, calculator.calculateTotal(prices, false), 0.001);
    }

    @Test
    void testPositivePricesWithoutVip_PathCoverage() {
        double[] prices = {50.0, 50.0};
        assertEquals(100.0, calculator.calculateTotal(prices, false), 0.001);
    }

    @Test
    void testMixedPricesWithVip_PathCoverage() {
        double[] prices = {100.0, -50.0, 100.0};
        assertEquals(180.0, calculator.calculateTotal(prices, true), 0.001);
    }
}
