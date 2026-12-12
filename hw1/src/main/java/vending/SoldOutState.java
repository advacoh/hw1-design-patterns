package vending;

public final class SoldOutState implements MachineState {

    @Override
    public String insertCoin(VendingMachine machine) {
        return "Sold out. Coin returned.";
    }

    @Override
    public String pressButton(VendingMachine machine) {
        return "Sold out.";
    }

    @Override
    public String refund(VendingMachine machine) {
        return "No coin to refund.";
    }

    @Override
    public String restock(VendingMachine machine, int count) {
        machine.addSnacks(count);
        machine.setState(new IdleState());
        return "Restocked.";
    }

    @Override
    public String name() {
        return "SoldOut";
    }
}
