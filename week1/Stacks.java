package week1;

import java.util.Scanner;

public class Stacks {
    int []arr;
    int top;
    int n;
    Stacks(int n) {
        arr = new int[n];
        this.n = n;
        top = -1;
    }
    boolean isEmpty() {
        return top == -1;
    }
    boolean isFull() {
        return top == n - 1;
    }
    void push(int val) {
        if(isFull()) {
            System.out.println("Stack is Full");
            return;
        }
        System.out.println("Item inserted");
        top++;
        arr[top] = val;
    }
    int pop() {
        if(isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return arr[top--];
    }
    int peek() {
        if(isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return arr[top];
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of stack");
        int n = sc.nextInt();

        Stacks stack = new Stacks(n);

        while(true) {
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Is full");
            System.out.println("5. Is empty");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the val");
                    int val = sc.nextInt();
                    stack.push(val);
                    break;
                case 2:
                    System.out.println("The popped value " + stack.pop());
                    break;
                case 3:
                    System.out.println("The top value " + stack.peek());
                    break;

                case 4:
                    System.out.println("The stack is full "+ stack.isFull());
                    break;

                case 5:
                    System.out.println("The stack is empty " + stack.isEmpty());
                    break;
            
                default:
                    return;
            }
        } 
    }
}