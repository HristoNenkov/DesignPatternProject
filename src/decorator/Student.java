package decorator;

import factory.*;

public interface Student {

    String getType();
    String getAbilities();

    void assignTask(Task task);
    Task getTask();
}
