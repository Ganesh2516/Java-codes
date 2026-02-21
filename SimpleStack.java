import java.util.ArrayList;
import java.util.Scanner;

public class SimpleStack {
    private ArrayList<Integer> stack;

    public SimpleStack() {
        stack = new ArrayList<>();
    }

    public static void main(String[] args) {
        SimpleStack simpleStack = new SimpleStack();
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("\nStack Operations Menu:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the element to push: ");
                    int element = sc.nextInt();
                    simpleStack.push(element);
                    break;
                case 2:
                    simpleStack.pop();
                    break;
                case 3:
                    System.out.println("Exiting program.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    public void push(int element) {
        stack.add(element);
        System.out.println("Element " + element + " pushed to stack.");
    }

    public void pop() {
        if (!stack.isEmpty()) {
            int element = stack.remove(stack.size() - 1);
            System.out.println("Element " + element + " popped from stack.");
        } else {
            System.out.println("Error: Stack is empty.");
        }
    }
}