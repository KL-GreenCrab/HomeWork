public class MyLinkedList {

    // Định nghĩa Node
    public static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    // In danh sách
    public static void printLinkedList(Node head) {
        if (head == null) {
            System.out.println("List is empty");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.value);
                temp = temp.next;
                if (temp != null) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();
        }
    }

    // Thêm vào đầu
    public static Node addToHead(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        return newNode;
    }

    // Thêm vào cuối
    public static Node addToTail(Node head, int value) {
        Node newNode = new Node(value);
        if (head == null)
            return newNode;

        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
        return head;
    }

    // Thêm vào vị trí cụ thể
    public static Node addToIndex(Node head, int value, int index) {
        if (index == 0) {
            return addToHead(head, value);
        }
        Node newNode = new Node(value);
        Node cur = head;
        int count = 0;
        while (cur != null) {
            if (count == index - 1) {
                newNode.next = cur.next;
                cur.next = newNode;
                break;
            }
            cur = cur.next;
            count++;
        }
        return head;
    }

    // Xóa ở đầu
    public static Node removeAtHead(Node head) {
        if (head == null)
            return null;
        return head.next;
    }

    // Xóa ở cuối
    public static Node removeAtTail(Node head) {
        if (head == null || head.next == null)
            return null;

        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        cur.next = null;
        return head;
    }

    // Xóa ở vị trí bất kỳ
    public static Node removeAtIndex(Node head, int index) {
        if (head == null || index < 0)
            return head;
        if (index == 0)
            return removeAtHead(head);

        Node cur = head;
        int count = 0;
        while (cur.next != null) {
            if (count == index - 1) {
                cur.next = cur.next.next;
                break;
            }
            cur = cur.next;
            count++;
        }
        return head;
    }

    // Hàm main chạy thử
    public static void main(String[] args) {
        Node head = null;

        // Thêm phần tử
        head = addToHead(head, 10);
        head = addToHead(head, 20);
        head = addToTail(head, 30);
        head = addToIndex(head, 25, 2);
        System.out.print("Danh sách sau khi thêm: ");
        printLinkedList(head);

        // Xóa phần tử
        head = removeAtHead(head);
        System.out.print("Sau khi xóa đầu: ");
        printLinkedList(head);

        head = removeAtTail(head);
        System.out.print("Sau khi xóa cuối: ");
        printLinkedList(head);

        head = removeAtIndex(head, 1);
        System.out.print("Sau khi xóa tại index 1: ");
        printLinkedList(head);
    }
}
