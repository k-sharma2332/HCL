import java.util.PriorityQueue;
import java.util.Scanner;

public class PriorityTaskScheduler {
    static class Task {
        private final int taskId;
        private final String taskName;
        private final int priority;

        public Task(int taskId, String taskName, int priority) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.priority = priority;
        }

        public int getTaskId() {
            return taskId;
        }

        public String getTaskName() {
            return taskName;
        }

        public int getPriority() {
            return priority;
        }

        @Override
        public String toString() {
            return "Task ID: " + taskId + ", Task Name: " + taskName + ", Priority: " + priority;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PriorityQueue<Task> taskQueue = new PriorityQueue<>(
            (t1, t2) -> Integer.compare(t2.getPriority(), t1.getPriority()));

        while (true) {
            System.out.println("\n==============TASK SCHEDULER==============");
            System.out.println("1. Add Task");
            System.out.println("2. Execute Next Task");
            System.out.println("3. View all pending tasks");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Task Name: ");
                    String taskName = sc.nextLine();

                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();
                    sc.nextLine();

                    taskQueue.add(new Task(id, taskName, priority));
                    System.out.println("Task Added Successfully");
                    break;

                case 2:
                    if (taskQueue.isEmpty()) {
                        System.out.println("No Data Available");
                    } else {
                        Task task = taskQueue.poll();
                        System.out.println("Executing Task");
                        System.out.println(task);
                    }
                    break;

                case 3:
                    if (taskQueue.isEmpty()) {
                        System.out.println("No Pending Tasks");
                    } else {
                        System.out.println("Next Task");
                        System.out.println(taskQueue.peek());
                    }
                    break;

                case 4:
                    if (taskQueue.isEmpty()) {
                        System.out.println("No Tasks Available");
                    } else {
                        System.out.println("Pending Tasks");
                        for (Task task : taskQueue) {
                            System.out.println(task);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Scheduler closed");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice. Please Try Again.");
            }
        }
    }
}
