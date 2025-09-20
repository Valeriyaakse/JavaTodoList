import Exceptions.NotFoundException;
import Exceptions.TaskAlreadyExistsException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ToDoService {
    private TaskRepository taskRepository;
    public ToDoService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public static Command getCommand(String command)  {
        Command foundedCommand = null;
        for (Command commands : Command.values()) {
            if (command.equalsIgnoreCase(commands.name())) {
                foundedCommand = commands;
            }
        }
        if (foundedCommand == null) throw new NotFoundException("Вы ввели неизвестную команду: " + command);
        return foundedCommand;
    }

    public static TaskStatus getTaskStatus(String taskStatus)  {
        TaskStatus foundedStatus = null;
        for (TaskStatus status : TaskStatus.values()) {
            if (taskStatus.equalsIgnoreCase(status.name())) {
                foundedStatus = status;
            }
        }
        if (foundedStatus == null) throw new NotFoundException("Такого статуса для задач нет: " + taskStatus);
        return foundedStatus;
    }

    public String addTask(String taskName, String taskBody, LocalDate deadline) {
        if (taskName == null || taskName.isBlank()) {
            return "Название задачи не может быть пустым";
        }
        if(taskRepository.findTaskByName(taskName) != null) {
            throw new TaskAlreadyExistsException("Такая задача уже есть");
        }
        Task task = new Task(taskName, taskBody, deadline);
        taskRepository.addTask(task);
        return "Задача успешно добавлена";
    }

    public String deleteTask(String taskNameForDelete) {
        if (taskNameForDelete == null) {
            return "Название задачи не может быть пустым";
        }
        if (taskRepository.findTaskByName(taskNameForDelete) == null) {
            throw new NotFoundException("Такой задачи нет");
        }
        Task taskForDelete = taskRepository.findTaskByName(taskNameForDelete);
        taskRepository.deleteTask(taskForDelete);
        return "Задача удалена";
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(taskRepository.getAllTask());
    }

    public String editTask(String oldTaskName, String newTaskName, String newTaskBody, TaskStatus newTaskStatus, LocalDate newDeadline) {
        Task task = taskRepository.findTaskByName(oldTaskName);
        if (task == null) {
            return "Задача '" + oldTaskName + "' не найдена";
        }
        if (newTaskName != null && !newTaskName.isBlank()) {
            task.setTaskName(newTaskName);
        }
        if (newTaskBody != null) {
            task.setTaskBody(newTaskBody);
        }
        if (newDeadline != null) {
            task.setDeadline(newDeadline);
        }
        if (newTaskStatus != null) {
            task.setTaskStatus(newTaskStatus);
        }
        return "Задача '" + oldTaskName + "' изменена";
    }

    public List<Task> filterTasksByStatus(String taskStatusForFilter)  {
      return taskRepository.filterTasks(getTaskStatus(taskStatusForFilter));
    }

    public List<Task> sortTasks(String typeOfSort)  {
        switch (typeOfSort) {
            case "срок":
                return taskRepository.sortedTasksByDeadline();
            case "статус":
                return taskRepository.sortedTasksByTaskStatus();
            default: throw new NotFoundException("Такого варианта сортировки нет");
        }
    }

    public void exitProgram() {
        System.out.println("Завершение программы");
        System.exit(0);
    }

    public void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст");
            return;
        }
        int index = 1;
        for (Task task : tasks) {
            System.out.printf("%d. Название: %s\n", index++, task.getTaskName());
            System.out.printf("   Описание: %s\n", task.getTaskBody());
            System.out.printf("   Статус: %s\n", task.getTaskStatus());
            System.out.printf("   Дедлайн: %s\n", task.getDeadline());
            System.out.println("------------------------------------");
        }
    }

}

