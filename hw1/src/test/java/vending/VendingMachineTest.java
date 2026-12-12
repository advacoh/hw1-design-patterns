package vending;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Public tests for Q4. The first group passes on the starter code; keep it green while refactoring. */
class VendingMachineTest {

    // ---------- existing behaviour (Q4a: must stay green) ----------

    @Test
    void buyingASnack() {
        VendingMachine vm = new VendingMachine(2);
        assertEquals("Coin accepted.", vm.insertCoin());
        assertEquals("HasCoin", vm.stateName());
        assertEquals("Here is your snack.", vm.pressButton());
        assertEquals(1, vm.snacks());
        assertEquals("Idle", vm.stateName());
    }

    @Test
    void pressingWithoutACoin() {
        VendingMachine vm = new VendingMachine(1);
        assertEquals("Insert a coin first.", vm.pressButton());
        assertEquals(1, vm.snacks());
    }

    @Test
    void lastSnackSellsOut() {
        VendingMachine vm = new VendingMachine(1);
        vm.insertCoin();
        vm.pressButton();
        assertEquals("SoldOut", vm.stateName());
        assertEquals("Sold out. Coin returned.", vm.insertCoin());
    }

    @Test
    void restockingASoldOutMachine() {
        VendingMachine vm = new VendingMachine(0);
        assertEquals("SoldOut", vm.stateName());
        assertEquals("Restocked.", vm.restock(5));
        assertEquals("Idle", vm.stateName());
        assertEquals(5, vm.snacks());
    }

    @Test
    void refund() {
        VendingMachine vm = new VendingMachine(3);
        vm.insertCoin();
        assertEquals("Coin returned.", vm.refund());
        assertEquals("Idle", vm.stateName());
    }

    // ---------- new behaviour (Q4b: fails on the starter code) ----------

    @Test
    void kickingMakesItSulk() {
        VendingMachine vm = new VendingMachine(3);
        assertEquals("Ouch! I'm not talking to you.", vm.kick());
        assertEquals("Sulking", vm.stateName());
        assertEquals("Hmph.", vm.insertCoin());
    }

    @Test
    void sulkingLastsThreeActions() {
        VendingMachine vm = new VendingMachine(3);
        vm.kick();
        vm.insertCoin();
        vm.pressButton();
        vm.refund();
        assertEquals("Idle", vm.stateName());
        assertEquals("Coin accepted.", vm.insertCoin());
    }
}
