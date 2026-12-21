package LL;

public class LinkedList {

    Node head;
    public int size;

    public LinkedList () {
        this.head = null;
        this.size = 0;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void addAtEnd(int val) {
        size += 1;
        if (head == null) {
            Node node = new Node(val);
            head = node;
            return ;
        }
        Node temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        Node newNode = new Node(val);
        temp.next = newNode;
    }

    public void removeFromEnd() {
        size -= 1;
        Node temp = head, prev = null;
        while(temp.next != null) {
            prev = temp;
            temp = temp.next;
        }
        prev.next = null;
    }
    public void addAtTop(int val) {
        size += 1;
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    public void removeFromTop() {
        size -= 1;
        head = head.next;
    }

    public int firstElement() {
        return head.val;
    }
}
