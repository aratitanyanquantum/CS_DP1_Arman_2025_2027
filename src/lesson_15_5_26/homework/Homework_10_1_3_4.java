package lesson_15_5_26.homework;

public class Homework_10_1_3_4 {
    public static void main() {
        Queue q1=new Queue(6);
        Queue.showcaseQueue(q1);
        Queue.Enqueue(q1,4);
        Queue.showcaseQueue(q1);
        Queue.Enqueue(q1,1);

        Queue.showcaseQueue(q1);
        Queue.Enqueue(q1,3);

        Queue.showcaseQueue(q1);
        Queue.Dequeue(q1);

        Queue.showcaseQueue(q1);
        Queue.Enqueue(q1,8);
        Queue.showcaseQueue(q1);
        Queue.Dequeue(q1);


    }
}
class Deque {
    private int[] stack;
    private int head;
    private int tail;
    Deque(int size) {
        stack = new int[size];
        head = 0;
        tail = -1;
    }
    public static void showcaseDeque(Deque q) {
        System.out.println();
        for (int i = 0; i < q.stack.length; i++) {
            System.out.print(q.stack[i] + " ");
        }
    }
    public int head(){
        return head;
    }
    public int tail(){
        return tail;
    }
    public static void EnqueueAtTail(Deque q, int obj){
        boolean isFull=true;
        for (int i = 0; i < q.stack.length; i++) {
            if  (q.stack[i] == 0) {
                isFull = false;
                break;
            }
        }
        if (isFull){
            System.out.println("Overflow");
            return;
        }
        q.tail++;
        q.stack[q.tail] = obj;
    }
    public static void EnqueueAtHead(Deque q, int obj){
        boolean isFull=true;
        for (int i = 0; i < q.stack.length; i++) {
            if  (q.stack[i] == 0) {
                isFull = false;
                break;
            }
        }
        if (isFull){
            System.out.println("Overflow");
            return;
        }
        for (int i = q.tail; i >= q.head; i--) {
            q.stack[i + 1] = q.stack[i];
        }

        q.stack[q.head] = obj;
        q.tail++;
    }
    public static int DequeueAtHead(Deque q){
        if (q.head>q.tail){
            System.out.println("Underflow");
            return 0;
        }
        int obj=q.stack[q.head];
        q.stack[q.head] = 0;
        q.head++;
        return obj;
    }
    public static int DequeueAtTail(Deque q){
        if (q.head>q.tail){
            System.out.println("Underflow");
            return 0;
        }
        int obj=q.stack[q.tail];
        q.stack[q.tail] = 0;
        q.tail--;
        return obj;
    }

}
//homework 10_1_5
class Queue {
    private int[] stack;
    private int head;
    private int tail;
    Queue(int size) {
        stack = new int[size];
        head = 0;
        tail = -1;
    }
    public static void showcaseQueue(Queue q) {
        System.out.println();
        for (int i = 0; i < q.stack.length; i++) {
            System.out.print(q.stack[i] + " ");
        }
    }
    public int head(){
        return head;
    }
    public int tail(){
        return tail;
    }
    public static void Enqueue(Queue q, int obj){
        boolean isFull=true;
        for (int i = 0; i < q.stack.length; i++) {
            if  (q.stack[i] == 0) {
                isFull = false;
                break;
            }
        }
        if (isFull){
            System.out.println("Overflow");
            return;
        }
        q.tail++;
        q.stack[q.tail] = obj;
    }
    public static int Dequeue(Queue q){
        if (q.head>q.tail){
            System.out.println("Underflow");
            return 0;
        }
        int obj=q.stack[q.head];
        q.stack[q.head] = 0;
        q.head++;
        return obj;
    }

}
