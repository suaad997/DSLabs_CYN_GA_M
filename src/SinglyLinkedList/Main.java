package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("Ali");
        slist.addFirst("Hassan");
        slist.addFirst("Basheer");
        slist.addFirst("Sultan");
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
        slist.removeFirst();
        slist.display();





    }
}
