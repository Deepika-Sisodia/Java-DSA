package LinkedList.Doubly_LinkedList;

public class DL_client {
    public static void main(String[] args){
        DL dl = new DL();
        dl.insertFirst(10);
        dl.insertFirst(20);
        dl.insertFirst(30);
        dl.insertFirst(40);
        dl.insertFirst(50);

        dl.Display();

        dl.insertLast(60);
        dl.insertLast(70);
        dl.Display();

        dl.insert(80, 10);
        dl.Display();

        System.out.println(dl.deleteFirst());
        System.out.println(dl.deleteFirst());
        dl.Display();

        System.out.println(dl.deleteLast());
        System.out.println(dl.deleteLast());
        dl.Display();

        System.out.println(dl.delete(20));
        dl.Display();
    }
}
