

package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GumballMachineModelCheckerTest {

    private static final int MAX_DEPTH = 5;
    private static final int[] INITIAL_GUMBALLS = {0, 1, 3};

    private static final List<String> EVENTS = List.of(
            "insertCoin",
            "ejectCoin",
            "turnCrank",
            "refill(2)"
    );

    @Test
    void boundedModelCheckerChecksAllSequences() {
        int checkedSequences = 0;
        int violatingSequences = 0;
        String shortestCounterexample = null;
        int shortestCounterexampleLength = Integer.MAX_VALUE;

        for (int initial : INITIAL_GUMBALLS) {
            for (int depth = 0; depth <= MAX_DEPTH; depth++) {

                List<List<String>> sequences = new ArrayList<>();
                generateSequences(new ArrayList<>(), depth, sequences);

                for (List<String> sequence : sequences) {
                    checkedSequences++;

                    String violation = checkSequence(initial, sequence);

                    if (violation != null) {
                        violatingSequences++;

                        if (sequence.size() < shortestCounterexampleLength) {
                            shortestCounterexample = violation;
                            shortestCounterexampleLength = sequence.size();
                        }
                    }
                }
            }
        }

        System.out.println("Checked sequences: " + checkedSequences);
        System.out.println("Violating sequences: " + violatingSequences);
        System.out.println("Shortest counterexample: "
                + (shortestCounterexample == null
                ? "none" : shortestCounterexample));

        assertEquals(0, violatingSequences,
                "Model checker found invariant violations: "
                        + shortestCounterexample);
    }

    private static void generateSequences(
            List<String> current,
            int targetDepth,
            List<List<String>> result) {

        if (current.size() == targetDepth) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (String event : EVENTS) {
            current.add(event);
            generateSequences(current, targetDepth, result);
            current.remove(current.size() - 1);
        }
    }

    private static String checkSequence(
            int initial,
            List<String> sequence) {

        GumballMachine machine = new GumballMachine(initial);

        String failure = checkInvariants(machine);

        if (failure != null) {
            return describeViolation(initial, sequence, machine, failure);
        }

        for (String event : sequence) {
            switch (event) {
                case "insertCoin" -> machine.insertCoin();
                case "ejectCoin" -> machine.ejectCoin();
                case "turnCrank" -> machine.turnCrank();
                case "refill(2)" -> machine.refill(2);
                default -> throw new IllegalArgumentException(
                        "Unknown event: " + event);
            }

            failure = checkInvariants(machine);

            if (failure != null) {
                return describeViolation(
                        initial, sequence, machine, failure);
            }
        }

        return null;
    }

    private static String checkInvariants(GumballMachine machine) {

        if (machine.getGumballs() < 0) {
            return "I1: gumballs must be >= 0";
        }

        if ((machine.getState() == GumballMachine.State.SOLD_OUT)
                != (machine.getGumballs() == 0)) {
            return "I2: SOLD_OUT iff gumballs == 0";
        }

        if (machine.hasCoin()
                != (machine.getState() == GumballMachine.State.READY)) {
            return "I3: hasCoin iff state == READY";
        }

        return null;
    }

    private static String describeViolation(
            int initial,
            List<String> sequence,
            GumballMachine machine,
            String failure) {

        return "initial=" + initial
                + ", sequence=" + sequence
                + ", failed=" + failure
                + ", state=" + machine.getState()
                + ", gumballs=" + machine.getGumballs()
                + ", hasCoin=" + machine.hasCoin();
    }
}
