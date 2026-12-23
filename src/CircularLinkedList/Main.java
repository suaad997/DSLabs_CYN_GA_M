package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(1);       //       1  3 4
        clist.addFirst(2);
        clist.addLast(3);
        clist.addLast(4);
        clist.addLast(31);
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst()); //1
        System.out.println(clist.getLast());//4
        clist.display(); //  1-->3-->4--> go first 1
        clist.rotate();
        clist.display();//3-->4-->1--> go first 3



    }
}
