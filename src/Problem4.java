import java.util.*;

public class Problem4 {

    static void insertAtBottom(Stack<Integer> stack, int x) {
        if (stack.isEmpty()) {
            stack.push(x);
            return;
        }

        int temp = stack.pop();
        insertAtBottom(stack, x);
        stack.push(temp);
    }
    static void reverse(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int x = stack.pop();
            reverse(stack);
            insertAtBottom(stack, x);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.println("Enter numbers (space-separated):");
        String input = sc.nextLine();

        String[] arr = input.split(" ");
        for (String s : arr) {
            stack.push(Integer.parseInt(s));
        }
            reverse(stack);

        System.out.println("Reversed stack:");        for (int num : stack) {
            System.out.print(num + " ");
        }
    }
}