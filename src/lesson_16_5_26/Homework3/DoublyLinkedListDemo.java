package lesson_16_5_26.Homework3;

public class DoublyLinkedListDemo {
    public static void main(String[] args) {

    }
}


class Node {
    int key;      // value
    Node next;   // reference to next node
    Node prev;   // reference to previous node

    Node() {}

    Node(int key) {
        this.key = key;
        this.next = null;
        this.prev = null;
    }
}

class LinkedList {
    private Node head;

    public LinkedList() {
        this.head = null;
    }

    // Traverse and print all nodes
    public void traverse() {
        Node x = head;

        while (x != null) {
            System.out.print(x.key + " ");
            x = x.next;
        }

        System.out.println();
    }

    // LIST-SEARCH(L, k)
    public Node search(int k) {
        Node x = head;

        while (x != null && x.key != k) {
            x = x.next;
        }

        return x; // returns null if not found
    }
    //Homework 3 exercise 4 below
    public Node searchV2(int k) {
        Node temp = new Node();
        temp.next = head;
        Node x = temp;

        while (x.next.key != k) {
            x = x.next;
        }

        return x; // returns null if not found
    }


    // LIST-INSERT(L, x)
    public void insert(Node x) {
        x.next = head;

        if (head != null) {
            head.prev = x;
        }

        head = x;
        x.prev = null;
    }

    // LIST-DELETE(L, x)
    public void delete(Node x) {
        if (x == null) {
            return;
        }

        if (x.prev != null) {
            x.prev.next = x.next;
        } else {
            head = x.next;
        }

        if (x.next != null) {
            x.next.prev = x.prev;
        }
    }

    // Delete by key
    public void deleteByKey(int k) {
        Node x = search(k);
        delete(x);
    }
}




