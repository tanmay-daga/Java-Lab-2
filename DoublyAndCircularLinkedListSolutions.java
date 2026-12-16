import java.util.Scanner;

public class DoublyAndCircularLinkedListSolutions {

    // Doubly Linked List Node
    static class DNode {
        int data;
        DNode prev, next;
        DNode(int data) { this.data = data; }
    }

    // Singly / Circular Linked List Node
    static class SNode {
        int data;
        SNode next;
        SNode(int data) { this.data = data; }
    }

    // HELPER METHODS 

    private static DNode buildDLL(Scanner sc, int n) {
        DNode head = null, tail = null;
        for (int i = 0; i < n; i++) {
            DNode node = new DNode(sc.nextInt());
            if (head == null) head = tail = node;
            else { tail.next = node; node.prev = tail; tail = node; }
        }
        return head;
    }

    private static void printDLLBoth(DNode head) {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        DNode curr = head, tail = null;
        StringBuilder f = new StringBuilder(), b = new StringBuilder();
        while (curr != null) {
            f.append(curr.data).append(curr.next != null ? " " : "");
            tail = curr;
            curr = curr.next;
        }
        while (tail != null) {
            b.append(tail.data).append(tail.prev != null ? " " : "");
            tail = tail.prev;
        }
        System.out.println(f);
        System.out.println(b);
    }

    private static SNode buildCLL(Scanner sc, int n) {
        SNode head = null, tail = null;
        for (int i = 0; i < n; i++) {
            SNode node = new SNode(sc.nextInt());
            if (head == null) head = tail = node;
            else { tail.next = node; tail = node; }
        }
        if (tail != null) tail.next = head;
        return head;
    }

    private static void printCLL(SNode head) {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        SNode curr = head;
        StringBuilder sb = new StringBuilder();
        do {
            sb.append(curr.data);
            curr = curr.next;
            if (curr != head) sb.append(" ");
        } while (curr != head);
        System.out.println(sb);
    }

    //  PART A: DOUBLY LINKED LIST 

    // Q1. Create a Doubly Linked List and Print It in Both Directions
    public static void solveQ1(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        printDLLBoth(head);
    }

    // Q2. Insert a Node at the Beginning and at the End of a Doubly Linked List
    public static DNode insertBegAndEndDLL(DNode head, int x, int y) {
        DNode newHead = new DNode(x);
        if (head != null) {
            newHead.next = head;
            head.prev = newHead;
        }
        head = newHead;

        DNode newTail = new DNode(y);
        DNode tail = head;
        while (tail.next != null) tail = tail.next;
        tail.next = newTail;
        newTail.prev = tail;
        return head;
    }

    public static void solveQ2(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int x = sc.nextInt(), y = sc.nextInt();
        head = insertBegAndEndDLL(head, x, y);
        printDLLBoth(head);
    }

    // Q3. Insert a Node After a Given Position in a Doubly Linked List
    public static DNode insertAfterPosDLL(DNode head, int x, int p) {
        DNode curr = head;
        for (int i = 0; i < p && curr != null; i++) curr = curr.next;
        if (curr == null) return head;
        DNode newNode = new DNode(x);
        newNode.next = curr.next;
        newNode.prev = curr;
        if (curr.next != null) curr.next.prev = newNode;
        curr.next = newNode;
        return head;
    }

    public static void solveQ3(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int x = sc.nextInt(), p = sc.nextInt();
        head = insertAfterPosDLL(head, x, p);
        printDLLBoth(head);
    }

    // Q4. Delete a Node at a Given Position in a Doubly Linked List
    public static DNode deleteAtPosDLL(DNode head, int k) {
        if (head == null) return null;
        if (k == 1) {
            head = head.next;
            if (head != null) head.prev = null;
            return head;
        }
        DNode curr = head;
        for (int i = 1; i < k && curr != null; i++) curr = curr.next;
        if (curr != null) {
            if (curr.prev != null) curr.prev.next = curr.next;
            if (curr.next != null) curr.next.prev = curr.prev;
        }
        return head;
    }

    public static void solveQ4(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int k = sc.nextInt();
        head = deleteAtPosDLL(head, k);
        printDLLBoth(head);
    }

    // Q5. Reverse a Doubly Linked List
    public static DNode reverseDLL(DNode head) {
        if (head == null || head.next == null) return head;
        DNode curr = head, temp = null;
        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }
        return temp.prev;
    }

    public static void solveQ5(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        head = reverseDLL(head);
        printDLLBoth(head);
    }

    // Q6. Delete All Occurrences of a Given Key in a Doubly Linked List
    public static DNode deleteAllOccurrencesDLL(DNode head, int x) {
        DNode curr = head;
        while (curr != null) {
            DNode nextNode = curr.next;
            if (curr.data == x) {
                if (curr == head) {
                    head = nextNode;
                    if (head != null) head.prev = null;
                } else {
                    if (curr.prev != null) curr.prev.next = curr.next;
                    if (curr.next != null) curr.next.prev = curr.prev;
                }
            }
            curr = nextNode;
        }
        return head;
    }

    public static void solveQ6(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int x = sc.nextInt();
        head = deleteAllOccurrencesDLL(head, x);
        printDLLBoth(head);
    }

    // Q7. Remove Duplicates from a Sorted Doubly Linked List
    public static DNode removeDuplicatesDLL(DNode head) {
        DNode curr = head;
        while (curr != null && curr.next != null) {
            if (curr.data == curr.next.data) {
                DNode dup = curr.next;
                curr.next = dup.next;
                if (dup.next != null) dup.next.prev = curr;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }

    public static void solveQ7(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        head = removeDuplicatesDLL(head);
        printDLLBoth(head);
    }

    // Q8. Check if a Doubly Linked List is a Palindrome
    public static boolean isPalindromeDLL(DNode head) {
        if (head == null) return true;
        DNode left = head, right = head;
        while (right.next != null) right = right.next;
        while (left != right && left.prev != right) {
            if (left.data != right.data) return false;
            left = left.next;
            right = right.prev;
        }
        return true;
    }

    public static void solveQ8(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        System.out.println(isPalindromeDLL(head) ? "Yes" : "No");
    }

    // Q9. Find Pairs with a Given Sum in a Sorted Doubly Linked List
    public static void findPairsDLL(DNode head, int target) {
        if (head == null) {
            System.out.println(-1);
            return;
        }
        DNode left = head, right = head;
        while (right.next != null) right = right.next;
        boolean found = false;
        while (left != right && right.next != left) {
            int sum = left.data + right.data;
            if (sum == target) {
                System.out.println(left.data + " " + right.data);
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }
        if (!found) System.out.println(-1);
    }

    public static void solveQ9(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int target = sc.nextInt();
        findPairsDLL(head, target);
    }

    // Q10. Rotate a Doubly Linked List by K Nodes
    public static DNode rotateDLL(DNode head, int k) {
        if (head == null || k == 0) return head;
        DNode curr = head;
        int count = 1;
        while (count < k && curr != null) {
            curr = curr.next;
            count++;
        }
        if (curr == null || curr.next == null) return head;

        DNode kthNode = curr;
        DNode newHead = kthNode.next;
        while (curr.next != null) curr = curr.next;

        curr.next = head;
        head.prev = curr;
        newHead.prev = null;
        kthNode.next = null;
        return newHead;
    }

    public static void solveQ10(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        int k = sc.nextInt();
        head = rotateDLL(head, k);
        printDLLBoth(head);
    }

    // Q11. Design Browser History
    static class BrowserHistory {
        static class HistoryNode {
            String url;
            HistoryNode prev, next;
            HistoryNode(String url) { this.url = url; }
        }
        private HistoryNode current;

        public BrowserHistory(String homepage) { current = new HistoryNode(homepage); }

        public void visit(String url) {
            HistoryNode newNode = new HistoryNode(url);
            current.next = newNode;
            newNode.prev = current;
            current = newNode;
        }

        public String back(int steps) {
            while (steps > 0 && current.prev != null) {
                current = current.prev;
                steps--;
            }
            return current.url;
        }

        public String forward(int steps) {
            while (steps > 0 && current.next != null) {
                current = current.next;
                steps--;
            }
            return current.url;
        }
    }

    public static void solveQ11(Scanner sc) {
        String homepage = sc.next();
        BrowserHistory bh = new BrowserHistory(homepage);
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equals("visit")) bh.visit(sc.next());
            else if (op.equals("back")) System.out.println(bh.back(sc.nextInt()));
            else if (op.equals("forward")) System.out.println(bh.forward(sc.nextInt()));
        }
    }

    // PART B: CIRCULAR LINKED LIST 

    // Q12. Create a Circular Linked List and Traverse It
    public static void solveQ12(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        printCLL(head);
    }

    // Q13. Check if a Linked List is Circular
    public static boolean isCircular(SNode head) {
        if (head == null) return true;
        SNode curr = head.next;
        while (curr != null && curr != head) curr = curr.next;
        return curr == head;
    }

    public static void solveQ13(Scanner sc) {
        int n = sc.nextInt();
        SNode head = null, tail = null;
        for (int i = 0; i < n; i++) {
            SNode node = new SNode(sc.nextInt());
            if (head == null) head = tail = node;
            else { tail.next = node; tail = node; }
        }
        int c = sc.nextInt();
        if (c == 1 && tail != null) tail.next = head;
        System.out.println(isCircular(head) ? "Yes" : "No");
    }

    // Q14. Insert a Node at the Beginning and at the End of a Circular Linked List
    public static SNode insertBegAndEndCLL(SNode head, int x, int y) {
        SNode newHead = new SNode(x);
        SNode newTail = new SNode(y);
        if (head == null) {
            newHead.next = newTail;
            newTail.next = newHead;
            return newHead;
        }
        SNode tail = head;
        while (tail.next != head) tail = tail.next;
        newHead.next = head;
        tail.next = newTail;
        newTail.next = newHead;
        return newHead;
    }

    public static void solveQ14(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        int x = sc.nextInt(), y = sc.nextInt();
        head = insertBegAndEndCLL(head, x, y);
        printCLL(head);
    }

    // Q15. Delete a Node with a Given Key from a Circular Linked List
    public static SNode deleteKeyCLL(SNode head, int x) {
        if (head == null) return null;
        if (head.data == x) {
            if (head.next == head) return null;
            SNode tail = head;
            while (tail.next != head) tail = tail.next;
            head = head.next;
            tail.next = head;
            return head;
        }
        SNode curr = head;
        while (curr.next != head && curr.next.data != x) curr = curr.next;
        if (curr.next.data == x) curr.next = curr.next.next;
        return head;
    }

    public static void solveQ15(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        int x = sc.nextInt();
        head = deleteKeyCLL(head, x);
        printCLL(head);
    }

    // Q16. Insert a Node into a Sorted Circular Linked List
    public static SNode sortedInsertCLL(SNode head, int x) {
        SNode newNode = new SNode(x);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        SNode curr = head;
        if (x <= head.data) {
            while (curr.next != head) curr = curr.next;
            curr.next = newNode;
            newNode.next = head;
            return newNode;
        }
        while (curr.next != head && curr.next.data < x) curr = curr.next;
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }

    public static void solveQ16(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        int x = sc.nextInt();
        head = sortedInsertCLL(head, x);
        printCLL(head);
    }

    // Q17. Split a Circular Linked List into Two Halves
    public static SNode[] splitCLL(SNode head) {
        SNode slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            fast = fast.next.next;
            slow = slow.next;
        }
        if (fast.next.next == head) fast = fast.next;
        SNode head1 = head;
        SNode head2 = slow.next;
        fast.next = head2;
        slow.next = head1;
        return new SNode[]{head1, head2};
    }

    public static void solveQ17(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        SNode[] halves = splitCLL(head);
        printCLL(halves[0]);
        printCLL(halves[1]);
    }

    // Q18. Reverse a Circular Linked List
    public static SNode reverseCLL(SNode head) {
        if (head == null || head.next == head) return head;
        SNode prev = null, curr = head, nextNode;
        do {
            nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        } while (curr != head);
        head.next = prev;
        return prev;
    }

    public static void solveQ18(Scanner sc) {
        int n = sc.nextInt();
        SNode head = buildCLL(sc, n);
        head = reverseCLL(head);
        printCLL(head);
    }

    // Q19. Insert at the Beginning of a Circular Doubly Linked List
    public static DNode insertAtBeginningCDLL(DNode head, int x) {
        DNode newNode = new DNode(x);
        if (head == null) {
            newNode.next = newNode;
            newNode.prev = newNode;
            return newNode;
        }
        DNode tail = head.prev;
        newNode.next = head;
        newNode.prev = tail;
        tail.next = newNode;
        head.prev = newNode;
        return newNode;
    }

    public static void solveQ19(Scanner sc) {
        int n = sc.nextInt();
        DNode head = buildDLL(sc, n);
        if (head != null) {
            DNode tail = head;
            while (tail.next != null) tail = tail.next;
            tail.next = head;
            head.prev = tail;
        }
        int x = sc.nextInt();
        head = insertAtBeginningCDLL(head, x);

        // Print forward and backward for CDLL
        DNode curr = head;
        StringBuilder f = new StringBuilder();
        do {
            f.append(curr.data);
            curr = curr.next;
            if (curr != head) f.append(" ");
        } while (curr != head);

        DNode tail = head.prev;
        curr = tail;
        StringBuilder b = new StringBuilder();
        do {
            b.append(curr.data);
            curr = curr.prev;
            if (curr != tail) b.append(" ");
        } while (curr != tail);

        System.out.println(f);
        System.out.println(b);
    }

    // Q20. Find the Winner of the Circular Game
    public static int findTheWinner(int n, int k) {
        SNode head = new SNode(1);
        SNode prev = head;
        for (int i = 2; i <= n; i++) {
            prev.next = new SNode(i);
            prev = prev.next;
        }
        prev.next = head;

        SNode curr = head;
        while (curr.next != curr) {
            for (int count = 1; count < k; count++) {
                prev = curr;
                curr = curr.next;
            }
            prev.next = curr.next;
            curr = prev.next;
        }
        return curr.data;
    }

    public static void solveQ20(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(findTheWinner(n, k));
    }

    // MAIN DISPATCHER 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Question Number (1-20): ");
        if (!sc.hasNextInt()) return;
        int q = sc.nextInt();
        switch (q) {
            case 1: solveQ1(sc); break;
            case 2: solveQ2(sc); break;
            case 3: solveQ3(sc); break;
            case 4: solveQ4(sc); break;
            case 5: solveQ5(sc); break;
            case 6: solveQ6(sc); break;
            case 7: solveQ7(sc); break;
            case 8: solveQ8(sc); break;
            case 9: solveQ9(sc); break;
            case 10: solveQ10(sc); break;
            case 11: solveQ11(sc); break;
            case 12: solveQ12(sc); break;
            case 13: solveQ13(sc); break;
            case 14: solveQ14(sc); break;
            case 15: solveQ15(sc); break;
            case 16: solveQ16(sc); break;
            case 17: solveQ17(sc); break;
            case 18: solveQ18(sc); break;
            case 19: solveQ19(sc); break;
            case 20: solveQ20(sc); break;
            
        }
    }
}
