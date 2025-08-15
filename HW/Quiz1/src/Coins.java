// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu

public class Coins {
    public static void main(String[] args) {
        /*
        int[] temp;
        temp =change(3.62, 4.00);    // returns array with the values {1, 1, 0, 3}
        for (int i : temp) {
            System.out.print(i + " ");
        }
        System.out.println();
        temp = change(5.01, 6.00);   // returns array with the values {3, 2, 0, 4}
        for (int i : temp) {
            System.out.print(i + " ");
        }
        System.out.println();
        temp = change(3.91, 4.00);    // returns array with the values {0, 0, 1, 4}
        for (int i : temp) {
            System.out.print(i + " ");
        }
        System.out.println();
        temp = change(0.22, 1.00);    // returns array with the values {3, 0, 0, 3}
        for (int i : temp) {
            System.out.print(i + " ");
        }
        System.out.println();
         */
    }

    public static int[] change(double total, double paid) {
        if (total < 0) {
            paid = total;
        }

        int[] coins = new int[4];
        coins[0] = 0;
        coins[1] = 0;
        coins[2] = 0;
        coins[3] = 0;
        double amountToBeReturned = paid - total;
        while (amountToBeReturned > 0.001) {
            if (amountToBeReturned > 0.25) {
                amountToBeReturned -= 0.25;
                coins[0]++;
            } else if (amountToBeReturned > 0.10) {
                amountToBeReturned -= 0.10;
                coins[1]++;
            } else if (amountToBeReturned > 0.05) {
                amountToBeReturned -= 0.05;
                coins[2]++;
            } else {
                amountToBeReturned -= 0.01;
                coins[3]++;
            }
        }
        return coins;
    }
}
