public class Main {
    public static void main(String[] args) {
        Animal an;
        Cow c = new Cow("Bossy");
        Dog dg = new Dog("Rover");
        Snake sn = new Snake("Ernie");

        an = c;
        an.speak();
        System.out.println(an.toString());
        an = dg;
        an.speak();
        System.out.println(an.toString());
        an = sn;
        an.speak();
        System.out.println(an.toString());

        System.out.println();
        System.out.println();

        Animal[] arr = new Animal[4];
        arr[0] = c;
        arr[1] = dg;
        arr[2] = sn;
        WorkingDog wd = new WorkingDog("worker");
        arr[3] = wd;
        WorkingDog temp = (WorkingDog) arr[3];
        temp.work();
        for (int i = 0; i < arr.length; i++) {
            arr[i].speak();
            System.out.println(arr[i].toString());
        }
    }
}
