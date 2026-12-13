class Vinay{
    int data;
    Vinay next;
    Vinay(int data){
        this.data = data;
        this.next = null;
    }
}
public class lengthoflinkedlist {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next=new Node(40);
        //Traversal
        int count =0;
        Node temp =head;
        while(temp!=null){
            count ++;
            temp = temp.next;
        }
        System.out.println(count);
    }
}
