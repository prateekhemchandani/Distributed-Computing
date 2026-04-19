import java.util.*;

public class Bankers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        System.out.print("Enter number of resources: ");
        int m = sc.nextInt();

        int[][] alloc = new int[n][m];
        int[][] max = new int[n][m];
        int[][] need = new int[n][m];
        int[] avail = new int[m];

        // Allocation matrix
        System.out.println("Enter Allocation Matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                alloc[i][j] = sc.nextInt();

        // Max matrix
        System.out.println("Enter Max Matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                max[i][j] = sc.nextInt();

        // Available resources
        System.out.println("Enter Available Resources:");
        for (int j = 0; j < m; j++)
            avail[j] = sc.nextInt();

        // Need = Max - Allocation
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                need[i][j] = max[i][j] - alloc[i][j];

        boolean[] finish = new boolean[n];
        int[] safeSeq = new int[n];
        int count = 0;

        // Banker's Algorithm
        while (count < n) {
            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (!finish[i]) {

                    boolean canExecute = true;

                    for (int j = 0; j < m; j++) {
                        if (need[i][j] > avail[j]) {
                            canExecute = false;
                            break;
                        }
                    }

                    if (canExecute) {
                        for (int j = 0; j < m; j++)
                            avail[j] += alloc[i][j];

                        safeSeq[count++] = i;
                        finish[i] = true;
                        found = true;
                    }
                }
            }

            if (!found) {
                System.out.println("System is NOT in safe state (Deadlock possible)");
                return;
            }
        }

        // Safe sequence output
        System.out.println("System is in SAFE state");
        System.out.print("Safe sequence: ");
        for (int i = 0; i < n; i++)
            System.out.print("P" + safeSeq[i] + " ");

        sc.close();
    }
}