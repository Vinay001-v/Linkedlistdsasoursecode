
public class addlastinlinkedlist {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public void addlast(int data){
        Node newNode = new Node(data);
        if(head == null) {
            head = tail= newNode;
            return;
        }
        tail.next = newNode;
            tail= newNode;


    }

    public static void main(String[] args) {
    addfirstinlinkedlist ll = new addfirstinlinkedlist();
    addlastinlinkedlist ss = new addlastinlinkedlist();
        ll.addFirst(1);
        ll.addFirst(2);
        ss.addlast(4);
        ss.addlast(5);
        System.out.println(head.next.data);
    }
}
