package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(2);
        dlist.addFirst(4);
        dlist.addLast(3);
        dlist.addLast(9);  //      2 1 3
        dlist.removeFirst();
        dlist.removeLast();
        System.out.println(dlist.getFirst());//2
        System.out.println(dlist.getLast());//3
        dlist.display();//null<--header<--> 2<--> 1<--> 3<-->trailer-->null

    }
}
