
public class Workshop {

    private String[] students;

    public Workshop(int seats) {
        students = new String[seats];
    }

    private int findName(String name) {
        for (int i = 0; i < students.length; i++) {
            if (name.equals(students[i])) {
                return i;
            }
        }

        return -1;
    }

    public boolean isRegistered(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }

        return findName(name) != -1;
    }

    public int freeSeats() {
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                count++;
            }
        }

        return count;
    }

    public boolean register(String name) {
        if (name == null || name.isEmpty() || isRegistered(name)) {
            return false;
        }

        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                students[i] = name;
                return true;
            }
        }

        return false;
    }

    public boolean cancel(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }

        int index = findName(name);

        if (index == -1) {
            return false;
        }

        students[index] = null;
        return true;
    }
}
