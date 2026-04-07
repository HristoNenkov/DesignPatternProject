package chainOfResponsibility;

import decorator.Student;

public class ZubrachEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Зубрач")) {
            System.out.println("Преподавателят взе изпита с решенията на: (" + student.getAbilities() + " за да реши " + student.getTask().getDescription() + ") и ги остави в ПЪРВАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}