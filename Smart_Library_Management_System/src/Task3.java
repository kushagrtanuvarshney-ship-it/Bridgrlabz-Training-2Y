public class Task3 {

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
            return "[" + bookId + "] " + title;
        }
    }

    // Doubly Linked List Node
    static class HistoryNode {
        Book data;
        HistoryNode next;
        HistoryNode prev;

        HistoryNode(Book data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Reading History
    static class ReadingHistory {
        HistoryNode head;
        HistoryNode tail;

        // Add book at the end
        public void addBook(Book book) {
            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }

            System.out.println("Added: " + book.title);
        }

        // Remove book using bookId
        public void removeBook(int bookId) {
            HistoryNode current = head;

            while (current != null) {

                if (current.data.bookId == bookId) {

                    if (current.prev != null) {
                        current.prev.next = current.next;
                    } else {
                        head = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    } else {
                        tail = current.prev;
                    }

                    System.out.println("Removed: " + current.data.title);
                    return;
                }

                current = current.next;
            }

            System.out.println("Book not found!");
        }

        // Display forward
        public void displayForward() {
            System.out.println("\nReading History (Forward):");

            HistoryNode current = head;

            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }
        }

        // Display backward
        public void displayBackward() {
            System.out.println("\nReading History (Backward):");

            HistoryNode current = tail;

            while (current != null) {
                System.out.println(current.data);
                current = current.prev;
            }
        }
    }

    public static void main(String[] args) {

        ReadingHistory history = new ReadingHistory();

        // Creating books
        Book b1 = new Book(101, "Java Basics", "James", 300);
        Book b2 = new Book(102, "Data Structures", "Mark", 400);
        Book b3 = new Book(103, "Python Guide", "Guido", 500);
        Book b4 = new Book(104, "Database Systems", "Raghu", 600);

        // Adding books
        history.addBook(b1);
        history.addBook(b2);
        history.addBook(b3);
        history.addBook(b4);

        // Display history
        history.displayForward();
        history.displayBackward();

        // Remove one book
        history.removeBook(102);

        // Display after removal
        history.displayForward();
        history.displayBackward();
    }
}