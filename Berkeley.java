import java.util.*;

public class Berkeley {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] time = new int[n];

        System.out.println("Enter times:");
        for (int i = 0; i < n; i++) {
            time[i] = sc.nextInt();
        }

        int masterTime = time[0]; // assume process 0 is master

        int[] offset = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            offset[i] = time[i] - masterTime;
            sum += offset[i];
        }

        int avgOffset = sum / n;

        System.out.println("\nAdjusted times:");

        for (int i = 0; i < n; i++) {
            int newTime = time[i] - offset[i] + avgOffset;
            System.out.println("Process " + i + " -> " + newTime);
        }

        sc.close();
    }
}