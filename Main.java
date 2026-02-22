import java.util.*;
import java.util.concurrent.*;

abstract class AbstractTask{
    protected String title;
    protected Date deadline;

    public AbstractTask(String title, Date deadline) {
        this.title = title;
        this.deadline = deadline;
    }

    public abstract void displayTask();
    public abstract void startTimer();

}

class TodoTask extends AbstractTask{
    public TodoTask(String title,Date deadline){
        super (title,deadline);
    }
    @Override
    public void displayTask(){
        System.out.println("Title: "+title +"| Deadline: "+deadline +" | Status: pending");
    }
    
    @Override
    public void startTimer(){
        long delay=deadline.getTime()-System.currentTimeMillis();
        if  (delay<=0){
            System.out.println("Deadline already passed for the task: "+ title);
            return;
        }
        ScheduledExecutorService scheduler=Executors.newScheduledThreadPool(1);
        scheduler.schedule(()->{
            System.out.println("Deadline reached for the task: "+title);
        },delay,TimeUnit.MILLISECONDS);


    }
}

class TaskManager{
    private List<AbstractTask> tasks= new ArrayList<>();

    public void addTask(AbstractTask task){
        tasks.add(task);
        task.displayTask();
        task.startTimer();
    }

    public void deleteTask(int index){
        if (index>=0 && index<tasks.size()){
            System.out.println("Deleting Task"+tasks.get(index).title);
            tasks.remove(index);
        }else{
            System.out.println("Task not found");

        }
    }

    public void showAllTasks(){
        System.out.println("-----All Tasks: -----");
        if (tasks.isEmpty()){
            System.out.println("No tasks found");
        }else{
            for (int i=0;i<tasks.size();i++){
                System.out.println((i+1)+" . ");
                tasks.get(i).displayTask();
            }

        }

    }


}

public class Main{
    public static void main(String[] args) {
        {
            Scanner sc=new Scanner(System.in);
            TaskManager manager=new TaskManager();
            int choice;

            do{
                System.out.println("\n---To Do List---");
                System.out.println("1. Add Task");
                System.out.println("2. Delete Task");
                System.out.println("3. Show all Tasks");
                System.out.println("4. Exit");
                System.out.println("Enter your choice: ");
                choice=sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                      System.out.print("Enter task title: ");
                      String title = sc.nextLine();
                      System.out.print("Enter deadline in seconds from now: ");
                      int seconds = sc.nextInt();
                      sc.nextLine();
                      Calendar cal = Calendar.getInstance();
                      cal.add(Calendar.SECOND, seconds);
                      Date deadline = cal.getTime();
                      AbstractTask newTask = new TodoTask(title, deadline);
                      manager.addTask(newTask);
                      break;
                    case 2:
                      manager.showAllTasks();
                      System.out.print("Enter task number to delete: ");
                      int index = sc.nextInt() - 1;
                      sc.nextLine();
                      manager.deleteTask(index);
                      break;
                    case 3:
                      manager.showAllTasks();
                      break;
                    case 4:
                      System.out.println("Exiting program...");
                      break;
                    default:
                      System.out.println("Invalid choice. Try again.");
                  }
            }while(choice!=4);
            sc.close();
        }
    }
}