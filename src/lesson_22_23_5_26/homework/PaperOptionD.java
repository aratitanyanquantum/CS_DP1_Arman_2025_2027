package lesson_22_23_5_26.homework;


public class PaperOptionD {
    public static void main(String[] args) {
        Cart[] line=new Cart[20];
        Cart cart1=new Cart();
        Cart cart2=new Cart();
        Cart cart3=new Cart();
        Cart cart4=new Cart();
        Cart cart5=new Cart();
        POSlist queueList = new POSlist();
        queueList.addLast(cart2);
        queueList.addLast(cart1);
        queueList.addLast(cart4);
        queueList.removeFirst();
        queueList.addLast(cart5);
        queueList.addLast (cart3);
        queueList.removeFirst();
    }

}
class POSline {
    private String id;
    private boolean active;
    private Cart[] line;
    //line replaced by SLL

    public POSline(String id, boolean active, Cart[] line) {
        this.id = id;
        this.active = active;
        this.line = line;
    }
    public POSline(String id, boolean active) {
        this.id = id;
        this.active = active;
        this.line = null;
    }

    Cart getLine(int n) {
        return line[n];
    }
    Cart []getLine() {
        return line;
    }
    public void joinLine (Cart newCart) {
        for (int i = 0; i < line.length; i++) {
            if (line[i] == null) {
                line[i] = newCart;
            }
            return;
        }
    }
    public Cart leaveLine(int n){
        Cart temp=getLine(n);
        for (int i = n+1; i < line.length; i++) {
            line[i-1]=line[i];
        }
        return temp;
    }
    public void printPOSline() {
        for (int i = 0; i < line.length; i++) {
            if (line[i] != null) {
                System.out.print("C"+" ");
            }
            else System.out.print("E"+" ");
        }
        System.out.println();
    }
}
class Cart {
    private int itemCount;
    private double[] pricesQueue;
    private double totalPrice;
    private int[] itemsQntQueue;
}
class POSsystem{
    private int counterAmount;
    public POSline split(POSline p){
        POSline temp=null;
        for (int i=1;i<p.getLine().length;i=i+2){
            temp.joinLine(temp.getLine(i));
        }
        for (int i=1;i<p.getLine().length;i=i+2){
            p.leaveLine(i);
        }
        return temp;
    }

}
class CartNode {
    private Cart myCart;
    private CartNode next;

    public CartNode(Cart aCart) {
        this.myCart = aCart;
        this.next = null;
    }
    Cart getCart(){
            return this.myCart;
    }
    public CartNode getNext () {
            return this.next;
    }
    public void setNext (CartNode nextNode){
            this.next = nextNode;


    }


}
class POSlist{

    private CartNode head;
    public  POSlist(CartNode head){
        this.head = head;
    }
    public POSlist(){
        this.head = null;
    }
    public boolean isEmpty(){
        return this.head == null;
    }
    public void addLast(Cart x) {
        CartNode temp = new CartNode(x);
        temp.setNext(this.head);
        this.head = temp;
    }
    public Cart removeFirst(){
        if (isEmpty()){
            return null;
        }
        Cart temp=this.head.getCart();
        this.head=this.head.getNext();
        return temp;
    }
    public Cart leaveList(int n){
        int nodeCount=0;
        Cart temp=null;
        while (nodeCount<=n){
            temp=removeFirst();
            nodeCount++;
            addLast(temp);
        }
        return temp;
    }
}


