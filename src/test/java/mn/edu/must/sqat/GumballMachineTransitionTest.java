
package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GumballMachineTransitionTest {

    // 1. IDLE + insertCoin -> READY
    @Test
    void idleInsertCoinGoesToReady() {
        GumballMachine machine = new GumballMachine(3);

        assertTrue(machine.insertCoin());
        assertEquals(GumballMachine.State.READY, machine.getState());
        assertTrue(machine.hasCoin());
    }

    // 2. IDLE + ejectCoin -> IDLE (ignored)
    @Test
    void idleEjectCoinIsIgnored() {
        GumballMachine machine = new GumballMachine(3);

        assertFalse(machine.ejectCoin());
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertFalse(machine.hasCoin());
    }

    // 3. IDLE + turnCrank -> IDLE (ignored)
    @Test
    void idleTurnCrankIsIgnored() {
        GumballMachine machine = new GumballMachine(3);

        assertFalse(machine.turnCrank());
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertEquals(3, machine.getGumballs());
    }

    // 4. IDLE + refill -> IDLE
    @Test
    void idleRefillAddsGumballs() {
        GumballMachine machine = new GumballMachine(3);

        assertTrue(machine.refill(2));
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertEquals(5, machine.getGumballs());
    }

    // 5. READY + insertCoin -> READY (ignored)
    @Test
    void readyInsertCoinIsIgnored() {
        GumballMachine machine = new GumballMachine(3);
        machine.insertCoin();

        assertFalse(machine.insertCoin());
        assertEquals(GumballMachine.State.READY, machine.getState());
        assertTrue(machine.hasCoin());
    }

    // 6. READY + ejectCoin -> IDLE
    @Test
    void readyEjectCoinReturnsToIdle() {
        GumballMachine machine = new GumballMachine(3);
        machine.insertCoin();

        assertTrue(machine.ejectCoin());
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertFalse(machine.hasCoin());
    }

    // 7. READY + turnCrank, gumballs > 1 -> IDLE
    @Test
    void readyTurnCrankWithMoreThanOneGumballGoesToIdle() {
        GumballMachine machine = new GumballMachine(3);
        machine.insertCoin();

        assertTrue(machine.turnCrank());
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertEquals(2, machine.getGumballs());
        assertFalse(machine.hasCoin());
        assertEquals(1, machine.getDispensed());
    }

    // 8. READY + turnCrank, gumballs == 1 -> SOLD_OUT
    @Test
    void readyTurnCrankWithLastGumballGoesToSoldOut() {
        GumballMachine machine = new GumballMachine(1);
        machine.insertCoin();

        assertTrue(machine.turnCrank());
        assertEquals(GumballMachine.State.SOLD_OUT, machine.getState());
        assertEquals(0, machine.getGumballs());
        assertEquals(1, machine.getDispensed());
    }

    // 9. READY + refill -> READY
    @Test
    void readyRefillKeepsReadyState() {
        GumballMachine machine = new GumballMachine(3);
        machine.insertCoin();

        assertTrue(machine.refill(2));
        assertEquals(GumballMachine.State.READY, machine.getState());
        assertEquals(5, machine.getGumballs());
        assertTrue(machine.hasCoin());
    }

    // 10. SOLD_OUT + insertCoin -> SOLD_OUT (ignored)
    @Test
    void soldOutInsertCoinIsIgnored() {
        GumballMachine machine = new GumballMachine(0);

        assertFalse(machine.insertCoin());
        assertEquals(GumballMachine.State.SOLD_OUT, machine.getState());
        assertFalse(machine.hasCoin());
    }

    // 11. SOLD_OUT + ejectCoin -> SOLD_OUT (ignored)
    @Test
    void soldOutEjectCoinIsIgnored() {
        GumballMachine machine = new GumballMachine(0);

        assertFalse(machine.ejectCoin());
        assertEquals(GumballMachine.State.SOLD_OUT, machine.getState());
    }

    // 12. SOLD_OUT + turnCrank -> SOLD_OUT (ignored)
    @Test
    void soldOutTurnCrankIsIgnored() {
        GumballMachine machine = new GumballMachine(0);

        assertFalse(machine.turnCrank());
        assertEquals(GumballMachine.State.SOLD_OUT, machine.getState());
        assertEquals(0, machine.getGumballs());
    }

    // 13. SOLD_OUT + refill -> IDLE
    @Test
    void soldOutRefillGoesToIdle() {
        GumballMachine machine = new GumballMachine(0);

        assertTrue(machine.refill(2));
        assertEquals(GumballMachine.State.IDLE, machine.getState());
        assertEquals(2, machine.getGumballs());
    }
}
