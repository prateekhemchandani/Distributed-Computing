import java.util.*;

public class LoadBalancing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        // input number of tasks
        System.out.print("Enter number of tasks: ");
        int tasks = sc.nextInt();

        int[] load = new int[n];  // load on each process

        // assign tasks one by one
        for (int i = 0; i < tasks; i++) {
            int process = i % n;   // round robin
            load[process]++;

            System.out.println("Task " + i + " assigned to Process " + process);
        }

        // final load
        System.out.println("\nFinal Load on each process:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + i + " → " + load[i] + " tasks");
        }

        sc.close();
    }
}