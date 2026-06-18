import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    //constructor vacio
    public TaskManager() {
    }

    public void addTask(String description){
        tasks.add(new Task(description));
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }


    public void  markAsDone(String description){
        for(Task task : getTasks()){
            if(task.getDescription().equals(description)){
                task.setDone(true);
            }
        }

    };

    public ArrayList<Task> getPendingTasks(){
        ArrayList<Task> pendingTasks = new ArrayList<>();
        for(Task task: getTasks()){
            if(!task.isDone()){
                pendingTasks.add(task);
            }
        }
        return pendingTasks;
    };
}
