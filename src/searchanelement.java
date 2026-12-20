class vivek{
    int data;
    vivek next;
    vivek(int data){
        this.data=data;
        this.next=null;
    }
}
public class searchanelement {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        int target = 30;
            Node temp = head;
            boolean found = false;
            while(temp!=null){
                if(temp.data==target){
                    found = true;
                }
                temp = temp.next;
            }
            if(found){
                System.out.println("element found");
        }else{
                System.out.println("Element not found");
            }
    }
}
