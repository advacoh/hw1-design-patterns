package vending;

public final class HasCoinState implements MachineState {

    @Override
    public String insertCoin(VendingMachine machine) {
        return "I already have your coin. Greedy.";
    }

    @Override
    public String pressButton(VendingMachine machine) {
        machine.dispenseSnack();
        machine.setState(machine.snacks() > 0 ? new IdleState() : new SoldOutState());
        return "Here is your snack.";
    }

    @Override
    public String refund(VendingMachine machine) {
        machine.setState(new IdleState());
        return "Coin returned.";
    }

    @Override
    public String restock(VendingMachine machine, int count) {
        machine.addSnacks(count);
        return "Restocked.";
    }

    @Override
    public String name() {
        return "HasCoin";
    }
}
