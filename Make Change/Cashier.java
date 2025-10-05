public class Cashier {
    private int moneyGiven;
    private int charged;
    private int change;
    private int[] denomination = {5000, 1000, 500, 100, 50, 20, 10};
    public int[] count;

    public Cashier() {
        this.count = new int[denomination.length];
    }

    public Cashier(int moneyGiven, int charged) throws Exception {
        if (moneyGiven < charged) {
            throw new Exception("Money should be greater than charged");
        }
        this.moneyGiven = moneyGiven;
        this.charged = charged;
        this.count = new int[denomination.length];
    }

    public int getCharged() {
        return charged;
    }

    public int getMoneyGiven() {
        return moneyGiven;
    }

    public int getTotalChange() {
        return moneyGiven - charged;
    }

    public void changeCalculate() {
        this.change = getTotalChange();
        for (int i = 0; i < denomination.length; i++) {
            if (change >= denomination[i]) {
                count[i] = change / denomination[i];
                change = change % denomination[i];
            }
        }
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("Amount Given By Cashier: " + moneyGiven + "\n");
        s.append("Amount Charged: " + charged + "\n");
        s.append("Change Given: " + getTotalChange() + "\n");
        s.append("Change Breakdown:\n");

        for (int i = 0; i < denomination.length; i++) {
            if (count[i] > 0) {
                s.append(count[i]).append(" x Rs ").append(denomination[i]).append("\n");
            }
        }
        return s.toString();
    }
}