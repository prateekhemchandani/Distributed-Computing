import java.util.*;

public class LoadBalancing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        System.out.print("Enter number of tasks: ");
        int tasks = sc.nextInt();

        int[] load = new int[n]; // load on each process

        // assign tasks
        for (int i = 0; i < tasks; i++) {

            // find least loaded process
            int minIndex = 0;
            for (int j = 1; j < n; j++) {
                if (load[j] < load[minIndex]) {
                    minIndex = j;
                }
            }

            // assign task
            load[minIndex]++;
            System.out.println("Task " + i + " assigned to Process " + minIndex);
        }

        // final load
        System.out.println("\nFinal Load on each process:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + i + " → " + load[i] + " tasks");
        }

        sc.close();
    }
}