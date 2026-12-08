package mn.edu.must.sqat;
public class GumballMachine {

    public enum State { IDLE, READY, SOLD_OUT }

    private State state;
    private boolean hasCoin;
    private int gumballs;
    private int dispensed = 0;

    public GumballMachine(int initialGumballs) {
        if (initialGumballs < 0) {
            throw new IllegalArgumentException("Сөрөг тоо байж болохгүй");
        }
        this.gumballs = initialGumballs;
        this.state = (initialGumballs == 0) ? State.SOLD_OUT : State.IDLE;
        this.hasCoin = false;
    }

    public boolean insertCoin() {
        if (state == State.IDLE) {
            hasCoin = true;
            state = State.READY;
            return true;
        }
        return false;
    }

    public boolean ejectCoin() {
        if (state == State.READY) {
            hasCoin = false;
            state = State.IDLE;
            return true;
        }
        return false;
    }

    public boolean turnCrank() {
        if (state != State.READY) {
            return false;
        }

        gumballs--;
        dispensed++;

        if (gumballs > 0) {
            hasCoin = false;
            state = State.IDLE;
        } else {
            hasCoin = false;
            state = State.SOLD_OUT;
        }

        return true;
    }

    public boolean refill(int n) {
        if (n <= 0) {
            return false;
        }

        gumballs += n;
        if (state == State.SOLD_OUT) {
            state = State.IDLE;
        }
        return true;
    }

    public State getState() {
        return state;
    }

    public boolean hasCoin() {
        return hasCoin;
    }

    public int getGumballs() {
        return gumballs;
    }

    public int getDispensed() {
        return dispensed;
    }
}