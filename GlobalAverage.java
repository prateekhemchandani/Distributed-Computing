import java.util.Scanner;

public class GlobalAverage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] values = new int[n];
        int sum = 0;

        // input values
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value of process " + i + ": ");
            values[i] = sc.nextInt();
            sum += values[i];
        }

        // calculate average
        double avg = (double) sum / n;

        System.out.println("\nTotal sum = " + sum);
        System.out.println("Global average = " + avg);

        // simulate broadcasting result
        System.out.println("\nBroadcasting average to all processes:");
        for (int i = 0; i < n; i++) {
            System.out.println("Process " + i + " receives average = " + avg);
        }

        sc.close();
    }
}