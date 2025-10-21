package week1;

public class Node {
    int data;
    Node next;
    Node() {

    }
    Node(int data) {
        this.data = data;
        next = null;
    }
    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

class LinkedList {
    static void print(Node head) {
        while(head != null) {
            System.out.println(head.data);
            head = head.next;
        }
    }
    static Node addNode(Node head, int val) {
        Node node = new Node(val);
        if(head == null) {
            return node;
        }
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;
        return head;
    }
    public static void main(String[] args) {
        Node head = null;
        head = addNode(head, 1 );
        print(head);
    }
}
