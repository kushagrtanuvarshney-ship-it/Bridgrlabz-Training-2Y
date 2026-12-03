public class Task1 {

    // Book class
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String toString() {
            return "[" + bookId + "] " + title +
                    " (Rs. " + price + ")";
        }
    }

    // Node class
    static class BookNode {
        Book data;
        BookNode next;

        BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Task 1: Remove Duplicates
    public static BookNode removeDuplicates(BookNode head) {

        BookNode current = head;

        while (current != null && current.next != null) {

            if (current.data.bookId == current.next.data.bookId) {

                current.next = current.next.next;

            } else {

                current = current.next;
            }
        }

        return head;
    }

    // Display Linked List
    public static void display(BookNode head) {

        BookNode current = head;

        while (current != null) {

            System.out.print(current.data + " -> ");

            current = current.next;
        }

        System.out.println("null");
    }

    // Main Method
    public static void main(String[] args) {

        Book b1 = new Book(101, "Data Structures", "Mark", 400);
        Book b2 = new Book(101, "Data Structures", "Mark", 400);
        Book b3 = new Book(102, "Java Basics", "James", 300);
        Book b4 = new Book(103, "Python Guide", "Guido", 600);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700);

        // Creating Singly Linked List
        BookNode head = new BookNode(b1);

        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        // Before Removing Duplicates
        System.out.println("Before Removing Duplicates:");
        display(head);

        // Remove Duplicates
        head = removeDuplicates(head);

        // After Removing Duplicates
        System.out.println("\nAfter Removing Duplicates:");
        display(head);
    }
}