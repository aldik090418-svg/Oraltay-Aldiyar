
public class Room {

    private String code;
    private int capacity;

    public Room(String code, int capacity) {
        this.code = code;
        this.capacity = capacity;
    }

    public String getCode() {
        return code;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean fits(int size) {
        return size >= 1 && size <= capacity;
    }

    public static Room choose(Room[] rooms, int size) {
        Room best = null;

        for (int i = 0; i < rooms.length; i++) {

            if (rooms[i].fits(size)) {

                if (best == null || rooms[i].getCapacity() < best.getCapacity()) {
                    best = rooms[i];
                }

            }
        }

        return best;
    }
}

