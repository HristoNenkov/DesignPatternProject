package chainOfResponsibility;

import decorator.Student;

public class ZubrachEvaluator extends Evaluator {

    @Override
    public void evaluate(Student student) {
        if (student.getType().equals("Зубрач")) {
            System.out.println("Преподавателят постави решението на: [" + student.getAbilities() + "] (който решава " + student.getTask().getDescription() + ") в ПЪРВАТА купчина.");
        } else if (next != null) {
            next.evaluate(student);
        }
    }
}