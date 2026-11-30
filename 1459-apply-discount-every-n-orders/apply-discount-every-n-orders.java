class Cashier {

    private int n;
    private int discount;
    private int customerCount;
    private int[] priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;

        priceMap = new int[201];

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) priceMap[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product, amount);
 */