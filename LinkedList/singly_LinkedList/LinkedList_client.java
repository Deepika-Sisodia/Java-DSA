public class LinkedList_client {
    public static void main(String[] args){
        LinkedList ll = new LinkedList();
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addFirst(50);
        ll.Display();

        ll.addLast(60);
        ll.addLast(70);
        ll.addLast(90);
        ll.Display();

        ll.addIndex(80, 2);
        ll.Display();

        System.out.println(ll.length());

        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteLast();

        ll.Display();

        ll.deleteLast();
        ll.Display();

        ll.deleteIndex(1);
        ll.Display();

        System.out.println(ll.find(10));

    }
}
