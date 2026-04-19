import java.net.StandardProtocolFamily;
import java.util.*;

public class BullyAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of processes: ");
        int n = sc.nextInt();

        boolean[] alive = new boolean[n];
        Arrays.fill(alive, true);

        int coordinator = n - 1; // highest ID initially
        System.out.println("Current coordinator: " + coordinator +" since it is the process with highest ID");
        
        System.out.println("Enter process to crash: ");
        int crash = sc.nextInt();
        alive[crash] = false;

        for(int i=0; i<n; i++){
            if(alive[i]){
                System.out.println("Process " + i + " is alive.");
                coordinator = i; // start election from this process
            }
        }
        System.out.println("New coordinator is: " + coordinator);
    }
}
