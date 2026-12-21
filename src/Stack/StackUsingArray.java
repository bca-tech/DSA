package Stack;

public class StackUsingArray {

    int[] arr;
    int size;

    public StackUsingArray() {
        this.arr = new int[1000];
        this.size = 0;
    }
    public int size() {
        return size;
    }

    public void push(int val) {
        arr[size] = val;
        size += 1;
    }
    public void pop() {
        size -= 1;
    }

    public int peek() {
        return arr[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void display() {
        for (int i = 0 ; i < size ; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }




}
