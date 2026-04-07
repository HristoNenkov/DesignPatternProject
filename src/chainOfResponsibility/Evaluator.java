package chainOfResponsibility;

import decorator.Student;

public abstract class Evaluator {
    protected Evaluator next;

    public void setNext(Evaluator next) {
        this.next = next;
    }

    public abstract void evaluate(Student student);
}