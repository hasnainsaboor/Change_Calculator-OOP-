public class Customer extends Person {
    private Cashier cashier;

    public Customer(String name, int id, int moneyGiven, int charged) throws Exception {
        super(name, id);
        this.cashier = new Cashier(moneyGiven, charged);
        cashier.changeCalculate();
    }

    public Cashier getCashier() {
        return cashier;
    }

    public String toString() {
        return super.toString() + "\n" + cashier.toString();
    }
}