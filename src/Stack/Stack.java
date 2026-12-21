package Stack;
import LL.LinkedList;
public class Stack {
    LinkedList ll;
    public Stack () {
        ll = new LinkedList();
    }
    public void push(int val) {
        ll.addAtTop(val);
    }
    public void display() {
        ll.display();
    }
    public void pop() {
        ll.removeFromTop();
    }
    public int peek() {
        return ll.firstElement();
    }

    public int size() {
        return ll.size;
    }

    public boolean isEmpty() {
        return ll.size == 0;
    }


}
