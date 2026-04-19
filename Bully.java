import java.util.*;

class Bully {
    static int n = 5;
    static boolean[] alive = {true, true, true, true, true};
    static int coordinator = 4; // highest ID initially

    static void election(int initiator) {
        System.out.println("Process " + initiator + " starts election");

        boolean higherAlive = false;

        for (int i = initiator + 1; i < n; i++) {
            if (alive[i]) {
                System.out.println("Process " + initiator + " -> Process " + i + " OK");
                higherAlive = true;
                election(i); // higher process takes over
                break;
            }
        }

        if (!higherAlive) {
            coordinator = initiator;
            System.out.println("Process " + initiator + " becomes COORDINATOR");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Current coordinator: " + coordinator);

        // simulate failure
        System.out.print("Enter process to crash: ");
        int crash = sc.nextInt();
        alive[crash] = false;

        System.out.println("Process " + crash + " crashed!");

        // start election
        System.out.print("Enter process to start election: ");
        int start = sc.nextInt();

        election(start);

        System.out.println("New coordinator: " + coordinator);
        sc.close(); 
    }
}