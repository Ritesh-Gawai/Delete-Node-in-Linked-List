import java.util.*;



        class Node {
            int val;
            Node next;
            Node(int val) {
                this.val = val;
            }
        }

        public class Main {

            // Function to delete a node (not the last node)
            public static void deleteNode(Node node) {
                node.val = node.next.val;
                node.next = node.next.next;
            }

            public static void printList(Node head) {
                Node temp = head;
                while (temp != null) {
                    System.out.print(temp.val + " ");
                    temp = temp.next;
                }
            }

            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();

                // Creating linked list
                Node head = new Node(sc.nextInt());
                Node curr = head;
                for (int i = 1; i < n; i++) {
                    curr.next = new Node(sc.nextInt());
                    curr = curr.next;
                }

                int delVal = sc.nextInt();

                // Find the node to delete
                Node temp = head;
                while (temp != null && temp.val != delVal) {
                    temp = temp.next;
                }

                // Delete the node (guaranteed not last node)
                if (temp != null && temp.next != null) {
                    deleteNode(temp);
                }

                // Print final list
                printList(head);
            }
        }

