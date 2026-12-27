
public class CameraLoan {

    private String borrower;

    public CameraLoan() {
        borrower = null;
    }

    public boolean isAvailable() {
        return borrower == null;
    }

    public boolean borrow(String name) {
        if (name == null || name.isEmpty() || !isAvailable()) {
            return false;
        }

        borrower = name;
        return true;
    }

    public boolean returnCamera(String name) {
        if (name == null || name.isEmpty() || !name.equals(borrower)) {
            return false;
        }

        borrower = null;
        return true;
    }
}

