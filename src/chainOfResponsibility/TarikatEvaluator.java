package chainOfResponsibility;

import decorator.Student;

public class TarikatEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Тарикат")) {
            System.out.println("Преподавателят постави решението на: [" + student.getAbilities() + "] (който решава " + student.getTask().getDescription() + ") във ВТОРАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}
