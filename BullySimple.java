import java.util.*;

public class BullySimple {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        boolean[] alive = new boolean[n];
        Arrays.fill(alive,true);

        // find current coordinator (highest alive)
        int coordinator = -1;
        for (int i = 0; i < n; i++) {
            if (alive[i]) coordinator = i;
        }

        System.out.println("Current coordinator: " + coordinator +" since it is the process with highest ID");

        // crash a process
        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();
        alive[crash] = false;

        System.out.println("Process " + crash + " crashed!");

        // start election
        System.out.print("Enter process to start election: ");
        int start = sc.nextInt();

        int newCoordinator = start;

        System.out.println("Election started by process " + start);

        // check higher processes
        for (int i = start + 1; i < n; i++) {
            if (alive[i]) {
                System.out.println("Process " + start + " -> Process " + i +" | OK");
                newCoordinator = i;
            }
            else
                System.out.println("Process " + start + " -> Process " + i +" | Process not alive");
        }

        coordinator = newCoordinator;

        System.out.println("New coordinator is: " + coordinator);

        sc.close();
    }
}