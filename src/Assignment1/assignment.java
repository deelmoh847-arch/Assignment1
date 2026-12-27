package Assignment1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class assignment {

    // ==================== Arrays (Even: 2, 4) ====================

    // Q2: Write a program in Java to remove a random element from an array.
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) return arr;
        Random rand = new Random();
        int randomIndex = rand.nextInt(arr.length);

        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != randomIndex) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    // Q4: Write a Java program to reverse an array.
    public static void reverseArray(int[] arr) {
        if (arr == null) return;
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // ==================== Singly Linked List (Even: 6, 8) ====================

    static class SNode {
        int data;
        SNode next;
        SNode(int data) { this.data = data; }
    }

    static class SinglyLinkedListEven {
        SNode head;

        public void add(int data) {
            SNode newNode = new SNode(data);
            if (head == null) { head = newNode; return; }
            SNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }

        // Q6: Write a function to rotate a linked list to the right by k places,
        // where k is a non-negative integer.
        public void rotateRight(int k) {
            if (head == null || head.next == null || k <= 0) return;

            SNode tail = head;
            int length = 1;
            while (tail.next != null) {
                tail = tail.next;
                length++;
            }

            k %= length;
            if (k == 0) return;

            tail.next = head;
            int stepsToNewHead = length - k;
            SNode newTail = head;
            for (int i = 1; i < stepsToNewHead; i++) {
                newTail = newTail.next;
            }
            head = newTail.next;
            newTail.next = null;
        }

        // Q8: Write a function to find the index of a given data value in a linked list;
        // if the data value is not found, return -1.
        public int indexOf(int target) {
            SNode temp = head;
            int index = 0;
            while (temp != null) {
                if (temp.data == target) return index;
                temp = temp.next;
                index++;
            }
            return -1;
        }

        public void printList() {
            SNode temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    // ==================== Doubly Linked List (Even: 10, 12) ====================

    static class DNode {
        int data;
        DNode prev, next;
        DNode(int data) { this.data = data; }
    }

    static class DoublyLinkedListEven {
        DNode head;

        public void add(int data) {
            DNode newNode = new DNode(data);
            if (head == null) { head = newNode; return; }
            DNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
        }

        // Q10: Write a function to remove duplicates elements from doubly Linked List.
        public void removeDuplicates() {
            HashSet<Integer> seen = new HashSet<>();
            DNode current = head;

            while (current != null) {
                if (seen.contains(current.data)) {
                    DNode nextNode = current.next;
                    if (current.prev != null) current.prev.next = current.next;
                    if (current.next != null) current.next.prev = current.prev;
                    current = nextNode;
                } else {
                    seen.add(current.data);
                    current = current.next;
                }
            }
        }

        // Q12: Write a function to search for an element in a doubly linked list.
        public int search(int target) {
            DNode temp = head;
            int index = 0;
            while (temp != null) {
                if (temp.data == target) return index;
                temp = temp.next;
                index++;
            }
            return -1;
        }

        public void printList() {
            DNode temp = head;
            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    // ==================== Circular Linked List (Even: 14, 16) ====================

    static class CNode {
        int data;
        CNode next;
        CNode(int data) { this.data = data; }
    }

    static class CircularLinkedListEven {
        CNode head;

        public void add(int data) {
            CNode newNode = new CNode(data);
            if (head == null) {
                head = newNode;
                newNode.next = head;
                return;
            }
            CNode temp = head;
            while (temp.next != head) temp = temp.next;
            temp.next = newNode;
            newNode.next = head;
        }

        // Q14: Write a function to delete a node from a specific position
        // in a circular linked list (0-based).
        public void deleteAtPosition(int position) {
            if (head == null || position < 0) return;

            if (position == 0) {
                if (head.next == head) {
                    head = null;
                    return;
                }
                CNode tail = head;
                while (tail.next != head) tail = tail.next;
                tail.next = head.next;
                head = head.next;
                return;
            }

            CNode temp = head;
            for (int i = 0; i < position - 1 && temp.next != head; i++) {
                temp = temp.next;
            }
            if (temp.next == head) return;
            temp.next = temp.next.next;
        }

        // Q16: Write a function to split a circular linked list into two halves.
        public CircularLinkedListEven[] splitIntoTwoHalves() {
            CircularLinkedListEven firstHalf = new CircularLinkedListEven();
            CircularLinkedListEven secondHalf = new CircularLinkedListEven();

            if (head == null || head.next == head) {
                firstHalf.head = head;
                return new CircularLinkedListEven[]{firstHalf, secondHalf};
            }

            CNode slow = head, fast = head;
            while (fast.next != head && fast.next.next != head) {
                fast = fast.next.next;
                slow = slow.next;
            }

            if (fast.next.next == head) {
                fast = fast.next;
            }

            firstHalf.head = head;
            secondHalf.head = slow.next;

            fast.next = secondHalf.head;
            slow.next = firstHalf.head;

            return new CircularLinkedListEven[]{firstHalf, secondHalf};
        }

        public void printList() {
            if (head == null) {
                System.out.println("Empty");
                return;
            }
            CNode temp = head;
            do {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println("(head)");
        }
    }

    public static void main(String[] args) {
        // Q2 & Q4
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Q2 Remove random: " + Arrays.toString(removeRandomElement(arr)));
        reverseArray(arr);
        System.out.println("Q4 Reverse array: " + Arrays.toString(arr));

        // Q6 & Q8
        SinglyLinkedListEven sll = new SinglyLinkedListEven();
        for (int x : new int[]{1, 2, 3, 4, 5}) sll.add(x);
        sll.rotateRight(2);
        System.out.print("Q6 Rotate right by 2: ");
        sll.printList();
        System.out.println("Q8 Index of 4: " + sll.indexOf(4));

        // Q10 & Q12
        DoublyLinkedListEven dll = new DoublyLinkedListEven();
        for (int x : new int[]{5, 2, 5, 8, 2, 9}) dll.add(x);
        dll.removeDuplicates();
        System.out.print("Q10 Remove duplicates: ");
        dll.printList();
        System.out.println("Q12 Search 8: " + dll.search(8));

        // Q14 & Q16
        CircularLinkedListEven cll = new CircularLinkedListEven();
        for (int x : new int[]{10, 20, 30, 40, 50, 60}) cll.add(x);
        cll.deleteAtPosition(2);
        System.out.print("Q14 Delete pos 2: ");
        cll.printList();

        CircularLinkedListEven[] halves = cll.splitIntoTwoHalves();
        System.out.print("Q16 Half 1: ");
        halves[0].printList();
        System.out.print("Q16 Half 2: ");
        halves[1].printList();
    }
}