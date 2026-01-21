package LinkedList.Doubly_LinkedList;

public class DL{
    Node head;
    private class Node{
        int val;
        Node next;
        Node prev;

        public Node(int val){
            this.val = val;
        }

        public Node(int val, Node next, Node prev){
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head!=null){
            head.prev = node;
        }
        head = node;
    }

    public void insertLast(int val){
        Node tail = head;
        while(tail.next!=null){
            tail = tail.next;
        }
        
        Node node = new Node(val);
        tail.next = node;
        node.prev = tail;
        tail = node;
        node.next = null;
    }

    public Node find(int after){
        Node temp = head;
        while(temp!=null){
            if(temp.val==after){
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void insert(int val, int after){
        Node node = new Node(val);
        Node temp = find(after);
        temp.next.prev = node;
        node.next = temp.next;
        temp.next = node;
        node.prev = temp;

    }

    public int deleteFirst(){
        int val = head.val;
        head = head.next;
        head.prev = null;
        return val;
    }

    public int deleteLast(){
        Node tail = head;
        while(tail.next!=null){
            tail = tail.next;
        }
        int val = tail.val;
        tail = tail.prev;
        tail.next = null;
        return val;
    }

    public int delete(int val){
        Node node = find(val);
        int value = node.val;
        node.prev.next = node.next;
        node.next.prev = node.prev;
        return value;
    }

    public void Display(){
        Node temp = head;
        Node last = null;
        while(temp!=null){
            System.out.print(temp.val+"->");
            last = temp;
            temp = temp.next;
        }
        System.out.println("END");
        System.out.println();

        System.err.println("Reverse Order:");
        while(last!=null){
            System.out.print(last.val+"->");
            last=last.prev;
        }
        System.out.println("END");
        System.out.println();
    }


    
}