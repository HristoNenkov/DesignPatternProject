package factory;

public class MisleadingTask implements Task {

    @Override
    public String getDescription() {
        return "Подвеждаща задача";
    }
}