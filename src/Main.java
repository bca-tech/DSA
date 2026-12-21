import LL.LinkedList;
//import Stack.Stack;
import java.util.*;
import Stack.StackUsingArray;

public class Main {

    public static void main(String[] args) {
//        LinkedList list = new LinkedList();
//        list.addAtEnd(1);
//        list.display();

        StackUsingArray stack = new StackUsingArray();
        stack.push(1);
        stack.push(2);
        stack.display();
        stack.pop();
        stack.display();
        stack.push(3);
        stack.display();
        int peek = stack.peek();
        int size = stack.size();
        boolean isEmpty = stack.isEmpty();
        System.out.println(peek + " " + size + " " + isEmpty);

        Stack<Integer> stack1 = new Stack();
        stack1.push(1);
        stack1.push(2);
        stack1.push(3);
        stack1.pop();
        System.out.println(stack1);

    }

}
