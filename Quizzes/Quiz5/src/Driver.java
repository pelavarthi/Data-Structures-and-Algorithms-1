import java.util.Random;

public class Driver {
    public static void main(String[] args) {
        Puzzle puzzle = new Puzzle();
        Random r = new Random();
        Double[] test = new Double[6];
        for (int i = 0; i < test.length; i++) {
            test[i] = (double)i;
        }
        double delim = test[3];
        int lines = 2;
        puzzle.fill(lines, test, delim);
    }
}
