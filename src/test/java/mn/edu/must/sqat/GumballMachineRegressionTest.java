package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GumballMachineRegressionTest {

    @Test
    void lastGumballDispensedShouldClearCoin() {
        GumballMachine machine = new GumballMachine(1);

        assertTrue(machine.insertCoin());
        assertTrue(machine.turnCrank());

        assertEquals(GumballMachine.State.SOLD_OUT, machine.getState());
        assertFalse(machine.hasCoin());
    }
}