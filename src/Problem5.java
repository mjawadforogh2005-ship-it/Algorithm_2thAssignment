import java.util.*;

public class Problem5 {

    public static int countStudents(int[] students, int[] samsas) {
        Queue<Integer> queue = new LinkedList<>();

        for (int s : students) {
            queue.add(s);
        }

        int i = 0;
        int count = 0;

        while (!queue.isEmpty() && count < queue.size()) {
            if (queue.peek() == samsas[i]) {
                queue.poll();
                i++;
                count = 0;
            } else {
                queue.add(queue.poll());
                count++;
            }
        }

        return queue.size();
    }

    // Convert string like [1,1,0,0] → int[]
    public static int[] parseArray(String input) {
        input = input.replaceAll("[\\[\\]\\s]", ""); // remove [ ] and spaces
        String[] parts = input.split(",");

        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String studentsLine = sc.nextLine(); // students = [1,1,0,0]
        String samsasLine = sc.nextLine();   // samsas = [0,1,0,1]

        // Extract only array part after =
        String studentsData = studentsLine.split("=")[1];
        String samsasData = samsasLine.split("=")[1];

        int[] students = parseArray(studentsData);
        int[] samsas = parseArray(samsasData);

        System.out.println(countStudents(students, samsas));
    }
}
