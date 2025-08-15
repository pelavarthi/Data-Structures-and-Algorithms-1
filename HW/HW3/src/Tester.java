public class Tester {
    public static void main(String[] args) {
        Player r = new Player("AAA", "forward", 1, 2,3, 0.4);
        Player q = new Player("BBB", "Forward", 1, 2, 3, 0.4);
        if (r.equals(q))
            System.out.println("equal   (incorrect)");
        else
            System.out.println("not equal  (correct)");

        System.out.println(r);
        System.out.println(q);
        q.setName("AAA");
        System.out.println(r);
        System.out.println(q);
        if (r.equals(q))
            System.out.println("equal   (correct)");
        else
            System.out.println("not equal   (incorrect)");
    }
}
