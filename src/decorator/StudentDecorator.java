package decorator;
import factory.Task;

public abstract class StudentDecorator implements Student {
    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public String getType() {
        return student.getType(); // Връща оригиналния тип (напр. "Зубрач")
    }

    @Override
    public String getAbilities() {
        return student.getAbilities();
    }

    @Override
    public void assignTask(Task task) { student.assignTask(task); }

    @Override
    public Task getTask() { return student.getTask(); }
}