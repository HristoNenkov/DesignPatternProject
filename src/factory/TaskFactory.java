package factory;

public class TaskFactory {
    public static Task createTask(String studentType) {

        switch (studentType) {
            case "Зубрач":
                return new MisleadingTask();
            case "Тарикат":
                return new EasyTask();
            case "Калитко":
                return new KnownTask();
            default:
                throw new IllegalArgumentException("Непознат тип студент!");
        }
    }
}