
import java.util.LinkedList;
import java.util.List;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    Node insertFront(Node head, Integer num) {
        Node newNode = new Node(num);
        newNode.next = head;
        return newNode;
    }

    Node reverse(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    void display(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}

public class ReverseLinkedList02 {
    public static void main(String[] args) {
        List<Integer> ll = new LinkedList<>();
        ll.add(1);
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.add(5);

        Node n = null;
        Node node = new Node(0);

        for (Integer i : ll) {
            n = node.insertFront(n, i);
        }

        System.out.print("Original list: ");
        node.display(n);

        n = node.reverse(n);

        System.out.print("Reversed list: ");
        node.display(n);
    }
}