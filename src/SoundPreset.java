
public class SoundPreset {

    private int[] levels;

    public SoundPreset(int[] levels) {

        if (levels == null || levels.length != 4) {
            throw new IllegalArgumentException();
        }

        this.levels = levels.clone();

        for (int i = 0; i < this.levels.length; i++) {
            if (this.levels[i] < 0 || this.levels[i] > 10) {
                throw new IllegalArgumentException();
            }
        }
    }

    public int[] getLevels() {
        return levels.clone();
    }

    public boolean setLevel(int index, int value) {

        if (index < 0 || index >= 4 || value < 0 || value > 10) {
            return false;
        }

        levels[index] = value;
        return true;
    }
}
