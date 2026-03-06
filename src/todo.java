import java.sql.SQLException;
import java.util.Scanner;

public class todo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TodoService service = new TodoServiceImpl();

        while (true) {

            System.out.println("\n===== TODO MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1 -> {
                        System.out.print("Enter task: ");
                        String task = sc.nextLine();
                        service.addTask(task);
                    }

                    case 2 -> service.viewTasks();

                    case 3 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        service.markTaskCompleted(id);
                    }

                    case 4 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        service.deleteTask(id);
                    }

                    case 5 -> {
                        System.out.println("Exiting...");
                        sc.close();
                        return;
                    }

                    default -> System.out.println("Invalid choice!");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}