package h1;

public class H1_main {

    public static void main(String[] args) {
        
        Node e = new Node(null);
        Node d = new Node(e);
        Node c = new Node(d);
        Node b = new Node(c);
        Node a = new Node(b);
        System.out.println(distance(a, a)); 
        System.out.println(distance(a, b)); 
        System.out.println(distance(a, d)); 
        System.out.println(distance(c, e)); 
    }

   
    public static int distance(Node x, Node y) {
        
        if (x == y) {
            return 0;
        }
         return 1 + distance(x.getNext(), y);
    }
}

class Node {
    private Node next;

    public Node(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
