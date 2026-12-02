import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderCalculatorTest {

    private final OrderCalculator calculator = new OrderCalculator();

    // --- BỘ TEST CHO ISSUE #1: STATEMENT COVERAGE ---

    @Test
    void testEmptyPrices_StatementCoverage() {
        // Đi qua nhánh D1 = True (return 0.0)
        assertEquals(0.0, calculator.calculateTotal(new double[]{}, false), 0.001);
    }

    @Test
    void testValidPricesWithVip_StatementCoverage() {
        // Đi qua D1 = False -> Vòng lặp -> D2 = True -> D3 = True -> return total
        double[] prices = {100.0, 200.0};
        assertEquals(270.0, calculator.calculateTotal(prices, true), 0.001);
    }
}