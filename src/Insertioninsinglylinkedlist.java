 class InsertionNode{
    int data;
    InsertionNode next;
 InsertionNode(int data){
 this.data = data;
 this.next = null;
 }
}
public class Insertioninsinglylinkedlist {
    public static void main(String[] args) {
        InsertionNode head= new InsertionNode(10);

        InsertionNode newNode = new InsertionNode(5);
            if(head==null){
                head = newNode;
            }else {
                InsertionNode temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
            InsertionNode temp = head;
            while(temp!=null){
                System.out.println(temp.data + " ");
                temp = temp.next;
            }
        System.out.println("null");
    }
    }

