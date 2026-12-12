package vending;

public class VendingMachine {

    private MachineState state;
    private int snacks;

    public VendingMachine(int snacks) {
        if (snacks < 0) {
            throw new IllegalArgumentException("snacks must be >= 0");
        }
        this.snacks = snacks;
        this.state = snacks > 0 ? new IdleState() : new SoldOutState();
    }

    public String insertCoin() {
        return state.insertCoin(this);
    }

    public String pressButton() {
        return state.pressButton(this);
    }

    public String refund() {
        return state.refund(this);
    }

    public String restock(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("count must be > 0");
        }
        return state.restock(this, count);
    }

    public String kick() {
        state = state.onKick();
        return "Ouch! I'm not talking to you.";
    }

    public int snacks() {
        return snacks;
    }

    public String stateName() {
        return state.name();
    }

    void setState(MachineState state) {
        this.state = state;
    }

    void addSnacks(int count) {
        snacks += count;
    }

    void dispenseSnack() {
        snacks--;
    }
}
