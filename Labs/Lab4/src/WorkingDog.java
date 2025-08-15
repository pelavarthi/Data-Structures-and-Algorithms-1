public class WorkingDog extends Dog implements Working{
    public WorkingDog(String nm)     {
        super(nm);    // builds ala parent
    }

    public void work() {
        speak();
        System.out.println("I can herd sheep and dogs");
    }

    public void testIt1() {
        System.out.println("One-WorkingDog");
    }
    public void testIt3() {
        System.out.println("Three-WorkingDog");
    }
}
