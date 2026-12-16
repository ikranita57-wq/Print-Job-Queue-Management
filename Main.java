package PrintJobQueueManagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        CircularArrayQueue queue = new CircularArrayQueue();

        int jobNumber = 101;
        int choice = -1;

        do {
            System.out.println("\n==================================");
            System.out.println(" PRINT JOB QUEUE MANAGEMENT");
            System.out.println("==================================");
            System.out.println("1. Add Print Job");
            System.out.println("2. Print Next Job");
            System.out.println("3. Display All Jobs");
            System.out.println("4. Queue Size");
            System.out.println("5. Check Empty");
            System.out.println("6. Check Full");
            System.out.println("7. Show Queue Information");
            System.out.println("8. Expand Capacity");
            System.out.println("9. Run Test Scenarios");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number!");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Student Name: ");
                    String name = input.nextLine().trim();

                    System.out.print("Document Name: ");
                    String document = input.nextLine().trim();

                    System.out.print("Number of Pages: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Pages must be a whole number!");
                        input.nextLine();
                        break;
                    }

                    int pages = input.nextInt();
                    input.nextLine();

                    if (name.isEmpty() || document.isEmpty() || pages <= 0) {
                        System.out.println("Invalid input! Try again.");
                        break;
                    }

                    String id = "J" + jobNumber++;

                    PrintJob job = new PrintJob(
                            id, name, document, pages
                    );

                    queue.enqueue(job);
                    break;

                case 2:
                    queue.dequeue();
                    break;

                case 3:
                    queue.displayAll();
                    break;

                case 4:
                    System.out.println("Queue Size: " + queue.size());
                    break;

                case 5:
                    System.out.println("Is Empty: " + queue.isEmpty());
                    break;

                case 6:
                    System.out.println("Is Full: " + queue.isFull());
                    break;

                case 7:
                    System.out.println("Size: " + queue.size());
                    System.out.println("Capacity: " + queue.getCapacity());
                    System.out.println("Front: " + queue.getFront());
                    System.out.println("Rear: " + queue.getRear());
                    break;

                case 8:
                    queue.expandCapacity();
                    break;

                case 9:
                    runTests();
                    break;

                case 10:
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        input.close();
    }

    public static void runTests() {

        CircularArrayQueue testQueue = new CircularArrayQueue();

        System.out.println("\n========== TEST 1 ==========");
        System.out.println("Size: " + testQueue.size());
        System.out.println("Empty: " + testQueue.isEmpty());
        testQueue.dequeue();

        System.out.println("\n========== TEST 2 ==========");

        for (int i = 101; i <= 104; i++) {
            testQueue.enqueue(new PrintJob(
                    "J" + i, "Student" + i,
                    "Document" + i, 5
            ));
        }

        System.out.println("Size: " + testQueue.size());
        System.out.println("Full: " + testQueue.isFull());
        System.out.println("Capacity: " + testQueue.getCapacity());

        System.out.println("\n========== TEST 3 ==========");

        testQueue.dequeue();
        testQueue.dequeue();

        System.out.println("Size: " + testQueue.size());

        System.out.println("\n========== TEST 4 ==========");

        testQueue.enqueue(new PrintJob(
                "J105", "Student105", "Document105", 5
        ));

        testQueue.enqueue(new PrintJob(
                "J106", "Student106", "Document106", 5
        ));

        System.out.println("Front: " + testQueue.getFront());
        System.out.println("Rear: " + testQueue.getRear());

        System.out.println("\n========== TEST 5 ==========");

        testQueue.enqueue(new PrintJob(
                "J107", "Student107", "Document107", 5
        ));

        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.displayAll();

        System.out.println("\n========== TEST 6 ==========");

        while (!testQueue.isEmpty()) {
            testQueue.dequeue();
        }

        System.out.println("Size: " + testQueue.size());
        System.out.println("Empty: " + testQueue.isEmpty());

        System.out.println("\n========== TEST 7 ==========");

        testQueue.enqueue(new PrintJob(
                "J108", "Student108", "Document108", 5
        ));

        testQueue.enqueue(new PrintJob(
                "J109", "Student109", "Document109", 3
        ));

        int oldSize = testQueue.size();
        int oldCapacity = testQueue.getCapacity();

        testQueue.expandCapacity();

        System.out.println("Old Capacity: " + oldCapacity);
        System.out.println("New Capacity: " + testQueue.getCapacity());
        System.out.println("Size unchanged: " +
                (oldSize == testQueue.size()));

        testQueue.displayAll();
    }
}