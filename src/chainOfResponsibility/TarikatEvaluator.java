package chainOfResponsibility;

import decorator.Student;

public class TarikatEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Тарикат")) {
            System.out.println("Преподавателят взе изпита с решенията на: (" + student.getAbilities() + " за да реши " + student.getTask().getDescription() + ") и ги остави във ВТОРАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}
