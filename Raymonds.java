import java.util.*;

class Raymonds{
    static class Node{
        Queue<Node> requestQueue = new LinkedList<>();
        int id;
        boolean hasToken = false;
        Node parent;

        Node(int id){
            this.id = id;
        }

        void requestCS(){
            System.out.println("Process "+id+" is requesting CS");
            if(!hasToken){
                parent.requestQueue.add(this);
                parent.sendRequest();
            }
            else{
                useCS();
            }
        }

        void sendRequest(){
            if(parent!=null && !parent.hasToken){
                parent.parent.requestQueue.add(parent);
                parent.parent.sendRequest();
            }
        }

        void useCS(){
            System.out.println("Process "+id+" is using CS");
            releaseCS();
        }

        void releaseCS(){
            System.out.println("Process "+id+" released CS");
            receiveToken();
        }

        void receiveToken(){
            hasToken=true;
            if(!requestQueue.isEmpty()){
                Node next = requestQueue.poll();
                hasToken=false;
                next.receiveToken();
            }
        }

        public static void main(String[] args) {
            Node p0 = new Node(0);
            Node p1 = new Node(1);
            Node p2 = new Node(2);

            p1.parent = p0;
            p2.parent = p0;

            p0.hasToken = true;
            p1.requestCS();
            p2.requestCS(); 
        }
    }
}
