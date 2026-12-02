import java.util.Scanner;

/*Stack of type integer, size should be fixed, Size should be decided on creating object.*/
interface StackInterface {

    void push(int item);
    int pop();
}

class FixedIntStack implements StackInterface {

    int top;
    int[] stack;

    FixedIntStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public void push(int item) {
        if (stack.length - 1 == top) {
            System.out.println("Stack is full");
        } else {
            stack[++top] = item;
        }
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return stack[top--];
        }
    }
}

class DynamicIntStack implements StackInterface {

    int top;
    int[] stack;

    DynamicIntStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public void push(int item) {
        if (stack.length - 1 == top) {
            System.out.println("Current stack is full, Increasing stack size");
            //Create new array, size * 2, Copy all the elements from stack, Point current array to new array.
            int[] newArray = new int[stack.length * 2];
            for (int i = 0; i <= stack.length - 1; i++) {
                newArray[i] = stack[i];
            }
            stack = newArray;
            stack[++top] = item;
        } else {
            stack[++top] = item;
        }
    }

    public void display() {
        System.out.println("Current stack size is : " + stack.length);
        System.out.print("Current stack Elements : ");
        for (int i = 0; i <= stack.length - 1; i++) {
            System.out.print(" - " + stack[i]);
        }
        System.out.println();
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return stack[top--];
        }
    }
}

public class StackEntry {

    public static void main() {
        FixedIntStack fStack1 = new FixedIntStack(2);
        DynamicIntStack dStack1 = new DynamicIntStack(2);

        System.out.println("Enter option :");
        System.out.println("1: Fixed stack");
        System.out.println("2: Dynanmic stack");
        System.out.println("0: Exit");

        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();
        do {
            switch (option) {
                case 1: //Fixed stack
                    System.out.println("You have selected Fixed Stack:");
                    System.out.println("1: Push");
                    System.out.println("2: Pop");
                    System.out.println("0: Exit");

                    option = sc.nextInt();

                    switch (option) {
                        case 1:
                            int item = sc.nextInt();
                            fStack1.push(item);
                            break;
                        case 2:
                            System.out.println("Stack item after pop: " + fStack1.pop());
                            break;
                        case 0:
                            System.out.println("User entered 0");
                            break;
                        default:
                            System.out.println("Invalid option!");
                    }
                    break;
                case 2: //Dynamic stack
                    System.out.println("You have selected Dynamic Stack:");
                    System.out.println("1: Push");
                    System.out.println("2: Pop");
                    System.out.println("0: Exit");
                    option = sc.nextInt();
                    switch (option) {
                        case 1:
                            int item = sc.nextInt();
                            dStack1.push(item);
                            dStack1.display();
                            break;
                        case 2:
                            System.out.println("Stack item after pop: " + dStack1.pop());
                            break;
                        case 0:
                            System.out.println("User entered 0");
                            break;
                        default:
                            System.out.println("Invalid option!");
                    }
            }
          }  while (option != 0);
        }
    }
