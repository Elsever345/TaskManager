import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        TaskManager taskManager = new TaskManager();


        while(true){

            System.out.println("""
                    ====== TASK MANAGER ======
                    1. Add task
                    2. Remove task
                    3. Update task
                    4. Mark task as completed
                    5. Show all tasks
                    6. Search tasks
                    7. Clear all tasks
                    8. Exit
                    Choose option:""");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice==8){
                break;
            }
            switch (choice) {
                case 1: {
                    System.out.println("1. Add Task");
                    System.out.println("Enter task title:");
                    String title = sc.nextLine();
                    System.out.println("Enter task description:");
                    String description = sc.nextLine();
                    taskManager.addTask(title, description);
                    break;
                }
                case 2: {
                    System.out.println("2. Remove Task");
                    System.out.println("Enter task id:");
                    int id = sc.nextInt();
                    taskManager.removeTask(id);
                    break;
                }
                case 3: {
                    System.out.println("3. Update Task");
                    System.out.println("Enter task id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter task title:");
                    String title = sc.nextLine();
                    System.out.println("Enter task description:");
                    String description = sc.nextLine();
                    taskManager.updateTask(id, title, description);
                    break;
                }
                case 4: {
                    System.out.println("4. Mark Task");
                    System.out.println("Enter task id:");
                    int id = sc.nextInt();
                    taskManager.markCompleted(id);
                    break;
                }
                case 5:
                    System.out.println("5. Show all tasks");
                    taskManager.getAllTasks();
                    break;
                case 6:
                    System.out.println("6. Search Task");
                    System.out.println("Enter keyword:");
                    String keyword = sc.nextLine();
                    taskManager.search(keyword);
                    break;
                case 7:
                    System.out.println("7. Clear all tasks");
                    System.out.println("Are you sure? (yes/no)");
                    String yesOrNo = sc.nextLine();
                    if (yesOrNo.equals("yes")) {
                        taskManager.clearAll();
                        System.out.println("Tasks cleared");
                    } else {
                        System.out.println("Tasks did not cleared");
                    }
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + choice);
            }
        }
        System.out.println(taskManager.tasks);
    }
}