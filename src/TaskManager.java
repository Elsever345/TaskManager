import java.util.ArrayList;

public class TaskManager {

    ArrayList<Task> tasks = new ArrayList<Task>();
    int nextId=1;

    public void addTask(String title, String description){
        Task task= new Task(nextId++, title, description, false);
        tasks.add(task);
    }

    public void removeTask(int id){
        var task= getTaskById(id);
        if(task==null){
            System.out.println("No such task");
        }else{
            tasks.remove(id);
        }
    }

    public void updateTask(int id, String newTitle, String newDescription){
        var task= getTaskById(id);
        if(task==null){
            System.out.println("No such task");
        }else{
            task.setTitle(newTitle);
            task.setDescription(newDescription);
        }

    }

    private Task getTaskById(int id){
        for(Task task : tasks){
            if(task.getId() == id){
                return task;
            }
        }
        return null;
    }

    public void markCompleted(int id){
        var task= getTaskById(id);
        if(task==null){
            System.out.println("No such task");
        }else{
            task.setCompleted(true);
        }
    }
    public void getAllTasks(){
        if(tasks.isEmpty()){
            System.out.println("No tasks available");
        }
        for(Task task : tasks){
            System.out.println(task);
        }
    }

    public void search(String keyword){
        for(Task task : tasks){
            if(task.getTitle().contains(keyword) || task.getDescription().contains(keyword) ){
                System.out.println(task);
            }
        }
    }

    public void clearAll(){
        tasks.clear();
    }

}
