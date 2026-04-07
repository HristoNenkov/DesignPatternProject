package chainOfResponsibility;

import decorator.Student;

public class KalitkoEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Калитко")) {
            System.out.println("Преподавателят постави решението на: [" + student.getAbilities() + "] (който решава " + student.getTask().getDescription() + ") в ТРЕТАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}
