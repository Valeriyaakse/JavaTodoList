public class Application {

    public static void main (String[]args){
        TaskRepository taskRepository = new TaskRepository();
        ToDoService toDoService = new ToDoService(taskRepository);
        ToDoController toDoController = new ToDoController(toDoService);
        toDoController.run();
    }
}
