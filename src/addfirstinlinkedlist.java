public class addfirstinlinkedlist {
    public static  class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        //1.create new node

        //2.mewNode next = head;
        newNode.next = head;
        //3. head = newNode
        head = newNode;
    }

    public static void main(String[] args) {
        addfirstinlinkedlist ll = new addfirstinlinkedlist();
        ll.addFirst(1);
        ll.addFirst(2);
        System.out.println(tail.data);
    }

}
