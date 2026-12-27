
public final class MealOrder {

    private final int wraps;
    private final int juices;

    public MealOrder(int wraps, int juices) {
        this.wraps = wraps;
        this.juices = juices;
    }

    public int total() {
        return wraps * 900 + juices * 300;
    }

    public MealOrder plus(MealOrder other) {
        return new MealOrder(
                this.wraps + other.wraps,
                this.juices + other.juices
        );
    }
}
