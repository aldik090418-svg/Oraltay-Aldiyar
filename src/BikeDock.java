
public class BikeDock {

    private int capacity;
    private int bikes;

    public BikeDock(int capacity, int bikes) {
        this.capacity = capacity;
        this.bikes = bikes;
    }

    public int getBikes() {
        return bikes;
    }

    public int freeSpaces() {
        return capacity - bikes;
    }

    public boolean moveTo(BikeDock target, int count) {

        if (target == null || target == this || count < 1) {
            return false;
        }

        if (count > bikes || count > target.freeSpaces()) {
            return false;
        }

        bikes -= count;
        target.bikes += count;

        return true;
    }
}

