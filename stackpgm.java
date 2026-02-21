import java.util.Scanner;

class stackpgm {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // Initializing stack with a default size
    public void initialize(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1;
    }

    // Method to push an element onto the stack
    public void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack overflow");
            return;
        }
        stackArray[++top] = value;
        System.out.println(value + " pushed into the stack");
    }

    // Method to pop an element from the stack
    public int pop() {
        if (top == -1) {
            System.out.println("Stack underflow");
            return -1;
        }
        int poppedElement = stackArray[top--];
        System.out.println(poppedElement + " popped from the stack");
        return poppedElement;
    }

    // Method to peek the top element of the stack
    public int top() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stackArray[top];
    }

    // Method to check if the stack is empty
    public boolean isEmpty() {
        return (top == -1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the size of the stack: ");
        int size = scanner.nextInt();

        stackpgm stack = new stackpgm();
        stack.initialize(size); // Initializing the stack with user-defined size

        System.out.println("Enter values to push into the stack (up to " + size + " values). Enter -1 to stop:");
        for (int i = 0; i < size; i++) {
            int value = scanner.nextInt();
            if (value == -1) {
                break;
            }
            stack.push(value);
        }

        // Peeking the top element
        System.out.println("Top element of the stack: " + stack.top());

        // Popping elements from the stack
        while (!stack.isEmpty()) {
            stack.pop();
        }

        // Checking if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());

        scanner.close();
    }
}