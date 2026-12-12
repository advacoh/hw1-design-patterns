package vending;

public final class IdleState implements MachineState {

    @Override
    public String insertCoin(VendingMachine machine) {
        machine.setState(new HasCoinState());
        return "Coin accepted.";
    }

    @Override
    public String pressButton(VendingMachine machine) {
        return "Insert a coin first.";
    }

    @Override
    public String refund(VendingMachine machine) {
        return "No coin to refund.";
    }

    @Override
    public String restock(VendingMachine machine, int count) {
        machine.addSnacks(count);
        return "Restocked.";
    }

    @Override
    public String name() {
        return "Idle";
    }
}
