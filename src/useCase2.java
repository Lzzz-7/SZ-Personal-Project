import java.util.Map;

public class useCase2 {
    private Map<String, Integer> schedule = new Map1L<>();
    Task taskA = new Task("gym", 9, 10);
    Task taskB = new Task("meeting", 11, 12);
    schedule.add(taskA);
    schedule.add(taskB);
    schedule.printAllScheduledTasks();
    schedule.remove(taskB);
    boolean availableAt11 = isAvailable(11);
    out.print("available at 11: ");
    if (availableAt11 == true) {
        out.println("Yes");
    } else {
        out.println("No");
    }
}
