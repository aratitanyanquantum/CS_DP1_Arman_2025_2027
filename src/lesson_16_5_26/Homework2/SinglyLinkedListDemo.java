package lesson_16_5_26.Homework2;
public class SinglyLinkedListDemo {
    public static void main(String[] args ) {
        SinglyLinkedList l1 = new SinglyLinkedList();
        l1.insert(new Node(26));
        l1.insert(new Node(4));
        l1.insert(new Node(3));
        l1.insert(new Node(6667));
        l1.traverse();
        l1.delete(new Node(3));
        l1.traverse();
    }
}
class Node {
    int key;
    Node next;
    Node() {}

    Node(int key) {
        this.key = key;
        this.next = null;
    }
}
class SinglyLinkedList {
    private Node head;
    public SinglyLinkedList() {
        this.head = null;
    }
    public void insert(Node x) {
        x.next = head;
        head = x;
    }
    public void traverse(){
        Node x=head;
        while(x!=null){
            System.out.print(x.key+" ");
            x=x.next;
        }
        System.out.println();
    }
    public void delete(Node x) {
        if (x == null) {
            return;
        }
        if (head == x) {
            head = head.next;
            return;
        }
        Node prev=head;
        Node current=head.next;
        while (current!=null) {
            if (current.key==x.key) {
                prev.next = current.next;
                return;
            }
            prev=current;
            current=current.next;
        }
    }
    public Node Search(int k) {
        Node x=head;
        while (x != null && x.key != k) {
            x = x.next;
        }

        return x; // returns null if not found
    }
    public void deleteByKey(int k) {
        Node x=Search(k);
        delete(x);

    }
    public int getHeadKey() {
        return  head.key;
    }
    public Node getHead(){
        return head;
    }


}
//Homework 3 ex. 2 below
class StackUsingSLL{
    private SinglyLinkedList stack;
    int top=-1;
    public StackUsingSLL() {
        this.stack = new SinglyLinkedList();
    }
    public void push(int x) {
        stack.insert(new Node(x));
        top++;
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return 0;
        }
        int temp=stack.getHeadKey();
        stack.delete(new Node(temp));
        top--;
        return temp;
    }
    public boolean isEmpty() {
        if (this.top==-1) {
            return true;
        }
        else return false;
    }
}
//Homework 3 ex. 3 below
class QueueUsingSLL{
    private SinglyLinkedList stack;
    public QueueUsingSLL() {
        this.stack = new SinglyLinkedList();
    }
    public int head(){
        return stack.getHeadKey();
    }
    public int tail(){
        int tail=-1;
        Node current=stack.getHead();
        while(current!=null){
            tail++;
            current=current.next;
        }
        return tail;
    }
    public void Enqueue(int x) {
        SinglyLinkedList newStack=new SinglyLinkedList();
        newStack.insert(new Node(x));
        Node temp=stack.getHead();
        while (newStack.getHeadKey()!=head()){
            newStack.insert(temp);
            temp=temp.next;
        }
    }
    public int Dequeue(){
        int temp= stack.getHeadKey();
        stack.delete(new Node(temp));
        return temp;
    }
}
