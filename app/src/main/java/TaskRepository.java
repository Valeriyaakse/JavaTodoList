import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.Getter;
@Getter
public class TaskRepository {
        private List<Task> tasks;

       public TaskRepository() {
            tasks = new ArrayList<>();
        }

        public void addTask(Task newTask) {
            tasks.add(newTask);
        }
        public void deleteTask(Task task)  {
            tasks.remove(task);
        }
       public List<Task> getAllTask() {
            return  tasks;
        }

       public Task findTaskByName(String taskName) {
            for (Task task: tasks) {
                if (task.getTaskName().equals(taskName))
                    return task;
            }
            return null;
        }

       public List<Task> filterTasks(TaskStatus taskStatus) {
            return  tasks.stream().filter(task -> task.getTaskStatus() == taskStatus).collect(Collectors.toCollection(ArrayList::new));
        }

       public List<Task> sortedTasksByDeadline() {
            return  tasks.stream().sorted(Comparator.comparing(Task::getDeadline)).collect(Collectors.toCollection(ArrayList::new));
        }
       public List<Task> sortedTasksByTaskStatus() {
            return tasks.stream().sorted(Comparator.comparing(Task::getTaskStatus)).collect(Collectors.toCollection(ArrayList::new));
        }
    }


