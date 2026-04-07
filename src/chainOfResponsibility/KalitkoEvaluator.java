package chainOfResponsibility;

import decorator.Student;

public class KalitkoEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Калитко")) {
            System.out.println("Преподавателят взе изпита с решенията на: (" + student.getAbilities() + " , за да реши " + student.getTask().getDescription() + ") и ги остави в  ТРЕТАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}
