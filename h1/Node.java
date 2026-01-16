package h1;

public class Node {
    private Node next;

    public Node(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return this.next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
