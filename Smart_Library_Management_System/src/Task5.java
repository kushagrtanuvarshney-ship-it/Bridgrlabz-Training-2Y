public class Task5 {

    // Book class
    static class Book {
        int bookId;
        String title;

        Book(int bookId, String title) {
            this.bookId = bookId;
            this.title = title;
        }

        public String toString() {
            return "[" + bookId + "] " + title;
        }
    }

    // Reservation class
    static class Reservation {
        int studentId;
        String studentName;
        Book book;

        Reservation(int studentId, String studentName, Book book) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.book = book;
        }

        public String toString() {
            return studentName + " (ID: " + studentId +
                    ") - " + book;
        }
    }

    // Queue Node
    static class QueueNode {
        Reservation data;
        QueueNode next;

        QueueNode(Reservation data) {
            this.data = data;
            this.next = null;
        }
    }

    // Reservation Queue
    static class ReservationQueue {

        QueueNode front;
        QueueNode rear;

        // Add reservation
        public void enqueue(Reservation reservation) {

            QueueNode newNode = new QueueNode(reservation);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }

            System.out.println("Added to Waitlist: " + reservation);
        }

        // Remove reservation
        public Reservation dequeue() {

            if (front == null) {
                System.out.println("Waitlist is Empty!");
                return null;
            }

            Reservation reservation = front.data;
            front = front.next;

            if (front == null) {
                rear = null;
            }

            return reservation;
        }

        // Display queue
        public void display() {

            System.out.println("\nReservation Waitlist:");

            if (front == null) {
                System.out.println("No reservations.");
                return;
            }

            QueueNode current = front;

            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {

        ReservationQueue queue = new ReservationQueue();

        // Creating books
        Book b1 = new Book(101, "Java Basics");
        Book b2 = new Book(102, "Data Structures");
        Book b3 = new Book(103, "Python Guide");

        // Creating reservations
        Reservation r1 = new Reservation(1, "Anjali", b1);
        Reservation r2 = new Reservation(2, "Rahul", b2);
        Reservation r3 = new Reservation(3, "Priya", b3);

        // Adding reservations
        queue.enqueue(r1);
        queue.enqueue(r2);
        queue.enqueue(r3);

        // Display waitlist
        queue.display();

        // Process reservations
        System.out.println("\nProcessing Reservations:");

        System.out.println("Processed: " + queue.dequeue());
        System.out.println("Processed: " + queue.dequeue());

        // Display remaining waitlist
        queue.display();
    }
}