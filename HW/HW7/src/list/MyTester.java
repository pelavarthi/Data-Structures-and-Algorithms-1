package list;

public class MyTester {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        ListIterator<String> it = list.front();
        list.insertAtHead("one");
        list.insertAtHead("two");
        list.insertAtHead("three");
        list.insertAtHead("four");
        list.insertAtHead("five");
        list.insertAtHead("six");
        list.insertAtHead("seven");
        list.insertAtHead("eight");
        list.insertAtHead("nine");
        list.insertAtHead("ten");
        list.insertAtHead("eleven");


        it.moveForward();
        it.moveForward();
        it.moveForward();
        it.moveBackward();
        it.moveBackward();
        list.insert(it, "twelve");

        System.out.println(list);

    }
}
