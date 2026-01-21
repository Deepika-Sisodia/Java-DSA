public class LinkedList{

    private Node head;
    private Node tail;
    private int size;

    public LinkedList(){
        size=0;
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int val){
            this.value = val;
        }

        public Node(int val, Node next){
            this.value = val;
            this.next = next;
        }

    }
//---------- Insertion -------------------//
    public void addFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail==null){
            tail = head;
            return;
        }
        size++;
    }

    public void addLast(int val){
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        if(tail==null){
            tail = head;
            return;
        }
        size++;

    }

    public void addIndex(int val, int index){
        if(index==0){
            addFirst(val);
        }
        else if(index==size-1){
            addLast(val);
        }

        else{
            Node prev = head;
            for(int i=1; i<index; i++){
                prev = prev.next;
            }
            Node node = new Node(val);
            node.next = prev.next;
            prev.next = node;

        }
        size++;

        
    }

    // ------------ Deletion ------------------ //

    public int deleteFirst(){
        int val = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return val;
    }

    public Node getNode(int index){
        Node temp = head;
        for(int i=0; i<index; i++){
            temp = temp.next;
        }
        return temp;

    }

    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        
        Node secondLast = getNode(size-2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;

    }

    public int deleteIndex(int index){
        if(index==0){
            deleteFirst();
        }
        if(index==size-1){
            deleteLast();
        }
        Node prev = getNode(index-1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        return val;
    }

    // ---------- Length -------------------- //

    public int length(){
        return size+1;
    }

    // ----------- Find ------------------- //

    public int find(int value){
        Node temp = head;
        while(temp!=null){
            if(temp.value==value){
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }

    // ----------- Display ------------------ //

    public void Display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value+"-->");
            temp = temp.next;
        }
        System.out.print("END");
        System.out.println();
    }
    
}