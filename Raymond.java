import java.util.*;

class Raymond {

    static class Node {
        int id;
        Node parent;
        Queue<Node> requestQueue = new LinkedList<>();
        boolean hasToken = false;

        Node(int id) {
            this.id = id;
        }

        // request critical section
        void requestCS() {
            System.out.println("Process " + id + " requests CS");

            if (!hasToken) {
                parent.requestQueue.add(this);
                parent.sendRequest();
            } else {
                useCS();
            }
        }

        // send request upward
        void sendRequest() {
            if (parent != null && !parent.hasToken) {
                parent.parent.requestQueue.add(parent);
                parent.parent.sendRequest();
            }
        }

        // receive token
        void receiveToken() {
            hasToken = true;
            if (!requestQueue.isEmpty()) {
                Node next = requestQueue.poll();
                hasToken = false;
                next.receiveToken();
            }
        }

        // use critical section
        void useCS() {
            System.out.println("Process " + id + " is using CS");
            releaseCS();
        }

        // release CS
        void releaseCS() {
            System.out.println("Process " + id + " released CS");
            receiveToken();
        }
    }

    public static void main(String[] args) {

        // create 3 processes (tree)
        Node p0 = new Node(0);
        Node p1 = new Node(1);
        Node p2 = new Node(2);

        // tree structure
        p1.parent = p0;
        p2.parent = p0;

        // initial token holder
        p0.hasToken = true;

        // requests
        p1.requestCS();
        p2.requestCS();
    }
}