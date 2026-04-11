import java.util.*;

public class Solution2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            list.add(sc.nextInt());
        }

        int Q = sc.nextInt();

        for (int i = 0; i < Q; i++) {
            String operation = sc.next();

            if (operation.equals("Insert")) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                list.add(x, y);
            }
            else if (operation.equals("Delete")) {
                int x = sc.nextInt();
                list.remove(x);
            }
        }

        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}