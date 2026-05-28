package lesson_15_5_26.homework;

public class Homework_10_1_1_2 {
    public static void main() {
        Stack s1=new Stack(6);
        Stack.push(s1,4);
        Stack.showcaseStack(s1);
        Stack.push(s1,1);
        Stack.showcaseStack(s1);
        Stack.push(s1,3);
        Stack.showcaseStack(s1);
        Stack.pop(s1);
        Stack.showcaseStack(s1);
        Stack.push(s1,8);
        Stack.showcaseStack(s1);
        Stack.pop(s1);
        Stack.showcaseStack(s1);


    }

}
class Stack {
    private int[] stack;
    Stack(int s) {
        stack = new int[s];
    }
    public static void showcaseStack(Stack s) {
        System.out.println();
        for (int i = 0; i < s.stack.length; i++) {
            System.out.print(s.stack[i] + " ");
        }
    }
    public boolean isEmpty() {
        if (this.top()==-1) {
            return true;
        }
        else return false;
    }
    public boolean isFull() {
        if (this.stack.length==this.top()){
            System.out.println("Technically full stack");
            return true;
        }
        else return false;
    }
    public int top(){
        int index=-1;
        for (int i=0;i<this.stack.length;i++){
            if (this.stack[i]!=0){
                index=i;
            }
            else break;
        }
        return index;
    }
    public static void push(Stack s1, int obj){
        if (s1.isFull()){
            System.out.println("Overflow");
            return;
        }
       else {
           s1.stack[s1.top()+1]=obj;
       }
    }
    public static int pop(Stack s1){
        if (s1.isEmpty()){
            System.out.println("Underflow");
            return 0;
        }
        else {
            int obj=s1.stack[s1.top()];
            s1.stack[s1.top()]=0;
            return obj;
        }

    }

}
class TwoStacks {

    private int[] stack;

    private int top1;
    private int top2;

    TwoStacks(int s) {
        stack=new int[s];

        top1=-1;
        top2=s;
    }

    public static void showcaseStack(TwoStacks s) {
        System.out.println();

        for (int i=0;i<s.stack.length;i++) {
            System.out.print(s.stack[i]+" ");
        }
    }

    public boolean isEmpty1() {
        return top1==-1;
    }
    public boolean isEmpty2() {
        return top2==stack.length;
    }

    public static void push1(TwoStacks s1,int obj) {

        if (s1.top1+1==s1.top2) {
            System.out.println("Overflow");
            return;
        }

        s1.top1++;
        s1.stack[s1.top1]=obj;
    }

    public static int pop1(TwoStacks s1) {

        if (s1.isEmpty1()) {
            System.out.println("Underflow");
            return 0;
        }

        int obj=s1.stack[s1.top1];
        s1.stack[s1.top1]=0;

        s1.top1--;

        return obj;
    }



    public static void push2(TwoStacks s1,int obj) {

        if (s1.top1+1==s1.top2) {
            System.out.println("Overflow");
            return;
        }

        s1.top2--;
        s1.stack[s1.top2]=obj;
    }

    public static int pop2(TwoStacks s1) {

        if (s1.isEmpty2()) {
            System.out.println("Underflow");
            return 0;
        }

        int obj=s1.stack[s1.top2];
        s1.stack[s1.top2]=0;

        s1.top2++;

        return obj;
    }
}