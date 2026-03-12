import java.util.*;

/*
EcoAware DSA Project
Searching  -> Linear Search
Sorting    -> Bubble Sort
Linked List
Stack
Queue
Hashing
*/

public class EcoAwareDSAProject {

    static Scanner sc = new Scanner(System.in);

    /* ---------------- LINKED LIST ---------------- */

    static class Node {
        String data;
        Node next;

        Node(String d) {
            data = d;
            next = null;
        }
    }

    static Node head = null;

    static void insertLocation(String d) {
        Node newNode = new Node(d);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    static void displayLocations() {
        Node temp = head;

        System.out.println("\nEco Locations:");
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    /* ---------------- LINEAR SEARCH ---------------- */

    static void linearSearch() {
        String locations[] = {"Recycling Center", "Organic Market", "Solar Hub"};

        System.out.println("Enter location to search:");
        sc.nextLine(); // clear buffer
        String key = sc.nextLine();

        for (int i = 0; i < locations.length; i++) {
            if (locations[i].equalsIgnoreCase(key)) {
                System.out.println("Location found at index " + i);
                return;
            }
        }

        System.out.println("Location not found");
    }

    /* ---------------- BUBBLE SORT ---------------- */

    static void bubbleSort() {
        int scores[] = {8, 5, 9, 3, 6};

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores.length - i - 1; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Eco Scores:");
        for (int i : scores) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    /* ---------------- STACK ---------------- */

    static void stackDemo() {
        Stack<String> stack = new Stack<>();

        stack.push("Plastic Bottle");
        stack.push("Paper");
        stack.push("Metal Can");

        System.out.println("Stack elements: " + stack);
        System.out.println("Pop element: " + stack.pop());
        System.out.println("Top element: " + stack.peek());
    }

    /* ---------------- QUEUE ---------------- */

    static void queueDemo() {
        Queue<String> queue = new LinkedList<>();

        queue.add("User1");
        queue.add("User2");
        queue.add("User3");

        System.out.println("Queue elements: " + queue);
        System.out.println("Dequeued element: " + queue.remove());
        System.out.println("Front element: " + queue.peek());
    }

    /* ---------------- HASHING ---------------- */

    static void hashingDemo() {
        HashMap<Integer, String> org = new HashMap<>();

        org.put(1, "Green Initiative");
        org.put(2, "Earth Care");
        org.put(3, "Ocean Cleanup");

        System.out.println("Organizations Hash Table:");
        System.out.println(org);
        System.out.println("Search ID 2 -> " + org.get(2));
    }

    /* ---------------- MAIN MENU ---------------- */

    public static void main(String args[]) {

        insertLocation("Recycling Center");
        insertLocation("Organic Market");
        insertLocation("Solar Hub");

        int choice;

        do {
            System.out.println("\n==== ECOAWARE DSA MENU ====");
            System.out.println("1. Search Location");
            System.out.println("2. Sort Eco Scores");
            System.out.println("3. Show Eco Locations");
            System.out.println("4. Recycling Stack Demo");
            System.out.println("5. User Queue Demo");
            System.out.println("6. Organization Hashing");
            System.out.println("0. Exit");
            System.out.println("Enter your choice:");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    linearSearch();
                    break;

                case 2:
                    bubbleSort();
                    break;

                case 3:
                    displayLocations();
                    break;

                case 4:
                    stackDemo();
                    break;

                case 5:
                    queueDemo();
                    break;

                case 6:
                    hashingDemo();
                    break;

                case 0:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);
    }
}