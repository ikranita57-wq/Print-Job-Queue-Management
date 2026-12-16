Print Job Queue Management System

1. Project Description

This project simulates a university shared printer using a Circular Array Queue in Java. It manages print jobs based on the First-In, First-Out (FIFO) principle.

2. Print Job Information

Each print job contains:

* Job ID
* Student Name
* Document Name
* Number of Pages

3. Main Operations

* enqueue() – Adds a new print job.
* dequeue() – Removes the first print job.
* size() – Returns the number of jobs.
* isEmpty() – Checks whether the queue is empty.
* isFull() – Checks whether the queue is full.
* displayAll() – Displays all waiting jobs.
* expandCapacity() – Doubles the queue capacity.

4. Circular Array Queue

The queue starts with a capacity of 4. It uses circular indexing with the modulo (%) operator. When the queue becomes full, its capacity doubles automatically.

5. FIFO Principle

FIFO means First In, First Out. The first print job added is the first job removed.

6. Test Scenarios

The project includes seven tests:

1. Empty queue handling.
2. Enqueue four jobs.
3. Dequeue two jobs.
4. Circular wrap-around.
5. Automatic capacity expansion.
6. Display and dequeue all jobs.
7. Manual capacity expansion.

7. Technologies

* Java
* IntelliJ IDEA
* Circular Array
* Data Structures and Algorithms

8. How to Run

1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Run the program.
4. Select the menu options to manage print jobs or run the seven test scenarios.

9. Conclusion

This project demonstrates how a Circular Array Queue manages print jobs efficiently while maintaining FIFO order.
