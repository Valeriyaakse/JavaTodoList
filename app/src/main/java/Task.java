
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter @Setter
@ToString
public class Task {
    private String taskName;
    private String taskBody;
    private TaskStatus taskStatus;
    private LocalDate deadline;

    Task(String taskName, String taskBody, LocalDate deadline){
        this.taskName = taskName;
        this.taskBody = taskBody;
        this.deadline = deadline;
        this.taskStatus = TaskStatus.TODO;
    }

}
