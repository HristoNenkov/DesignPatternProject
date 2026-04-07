package singleton;

public class University {
    private static University instance;

    // Приватен конструктор, за да не може да се създава с new отвън
    private University() {
    }

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public void startExam() {
        System.out.println("Изпитът в единствения и неповторим Университет започва!");
        System.out.println("------------------------------------------------------");
    }
}