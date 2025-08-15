public class Driver {
    public static void main(String[] args) {
        Password p = new Password("ba1n");
        System.out.println(p.getPassword());
        System.out.println(p.countDifferences("bax13", 0));

    }

}
