package decorator;
import factory.Task;

public class BasicStudent implements Student {

    private String type;
    private Task task;

    public BasicStudent(String type) {
        this.type = type;
    }

    @Override
    public String getType() { return type; }

    @Override
    public String getAbilities() { return type; }

    @Override
    public void assignTask(Task task) { this.task = task; }

    @Override
    public Task getTask() { return task; }
}