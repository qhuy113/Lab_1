public class OrderCalculator {

    public double calculateTotal(double[] prices, boolean isVip) {
        if (prices == null || prices.length == 0) { // Nhánh 1 (D1)
            return 0.0;
        }

        double total = 0.0;
        for (double price : prices) { // Vòng lặp (L1)
            if (price > 0) { // Nhánh 2 (D2)
                total += price;
            }
        }

        if (isVip) { // Nhánh 3 (D3)
            total = total * 0.9; // Giảm 10% cho VIP
        }

        return total;
    }

    public static void main(String[] args) {
        OrderCalculator calc = new OrderCalculator();
        double[] samplePrices = {100.0, -20.0, 50.0};
        System.out.println("Tong tien (VIP): " + calc.calculateTotal(samplePrices, true));
    }
}