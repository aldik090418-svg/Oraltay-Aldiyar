
public class TeamCard {

    private int[] scores;
    private int count;

    public TeamCard() {
        scores = new int[5];
        count = 0;
    }

    public boolean record(int score) {
        if (score < 0 || score > 10 || count >= 5) {
            return false;
        }

        scores[count] = score;
        count++;
        return true;
    }

    public int getCount() {
        return count;
    }

    public double average() {
        if (count == 0) {
            return 0.0;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += scores[i];
        }

        return (double) sum / count;
    }

    public int bestScore() {
        if (count == 0) {
            return 0;
        }

        int best = scores[0];

        for (int i = 1; i < count; i++) {
            if (scores[i] > best) {
                best = scores[i];
            }
        }

        return best;
    }
}
