package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(1);       //     2 1 3 4 31
        clist.addFirst(2);
        clist.addLast(3);
        clist.addLast(4);
        clist.addLast(31);
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());


    }
}
