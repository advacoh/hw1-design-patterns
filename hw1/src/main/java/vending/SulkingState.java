package vending;

public final class SulkingState implements MachineState {

    private static final int ACTIONS_TO_IGNORE = 3;

    private final MachineState previousState;
    private int remainingActions = ACTIONS_TO_IGNORE;

    SulkingState(MachineState previousState) {
        this.previousState = previousState;
    }

    @Override
    public String insertCoin(VendingMachine machine) {
        return ignoreAction(machine);
    }

    @Override
    public String pressButton(VendingMachine machine) {
        return ignoreAction(machine);
    }

    @Override
    public String refund(VendingMachine machine) {
        return ignoreAction(machine);
    }

    @Override
    public String restock(VendingMachine machine, int count) {
        return ignoreAction(machine);
    }

    @Override
    public MachineState onKick() {
        remainingActions = ACTIONS_TO_IGNORE;
        return this;
    }

    @Override
    public String name() {
        return "Sulking";
    }

    private String ignoreAction(VendingMachine machine) {
        remainingActions--;
        if (remainingActions == 0) {
            machine.setState(previousState);
        }
        return "Hmph.";
    }
}
