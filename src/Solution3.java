import java.util.*;

    public class Solution3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            Deque<Integer> shelf = new LinkedList<>();

            for (int i = 0; i < n; i++) {
                int op = sc.nextInt();

                if (op == 1) {
                    int x = sc.nextInt();
                    shelf.addFirst(x);
                } else if (op == 2) {
                    int x = sc.nextInt();
                    shelf.addLast(x);
                } else if (op == 3) {
                    System.out.println(shelf.removeFirst());
                } else if (op == 4) {
                    System.out.println(shelf.removeLast());
                }
            }
        }
    }

