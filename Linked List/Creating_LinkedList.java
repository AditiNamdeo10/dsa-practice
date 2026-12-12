class Node{
    int data;
    Node next;   //points to memory address of next 'node' type data
    
    //constructor to initialize variables
    Node(int data1, Node next1){
        this.data=data1;
        this.next=next1;
    }

    Node(int data1){
        this.data=data1;
        this.next=null;
    }
}

public class Creating_LinkedList{
    public static void main(String [] args){
        int [] arr={2,5,6,8};

        Node y=new Node(arr[0]);      //creating a new node object named 'y'
        System.out.println(y.data);   //printing data of y node
    }
}