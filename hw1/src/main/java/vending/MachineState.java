package vending;

public interface MachineState {
    String insertCoin(VendingMachine machine);

    String pressButton(VendingMachine machine);

    String refund(VendingMachine machine);

    String restock(VendingMachine machine, int count);

    default MachineState onKick() {
        return new SulkingState(this);
    }

    String name();
}
