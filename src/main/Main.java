package main;

import singleton.University;
import factory.TaskFactory;
import decorator.*;
import chainOfResponsibility.*;


public class Main {

    public static void main(String[] args) {

        University uni = University.getInstance();
        uni.startExam();

        Student s1 = new Telepathy(new BasicStudent("Зубрач"));
        Student s2 = new InfraredVision(new BasicStudent("Тарикат"));
        Student s3 = new WrinklingForehead(new Telepathy(new BasicStudent("Калитко")));
        Student s4 = new Telepathy(new BasicStudent("Тарикат"));

        s1.assignTask(TaskFactory.createTask(s1.getType()));
        s2.assignTask(TaskFactory.createTask(s2.getType()));
        s3.assignTask(TaskFactory.createTask(s3.getType()));
        s4.assignTask(TaskFactory.createTask(s4.getType()));

        Evaluator evaluator1 = new ZubrachEvaluator();
        Evaluator evaluator2 = new TarikatEvaluator();
        Evaluator evaluator3 = new KalitkoEvaluator();
        Evaluator evaluator4 = new TarikatEvaluator();

        evaluator1.setNext(evaluator2);
        evaluator2.setNext(evaluator3);
        evaluator3.setNext(evaluator4);

        evaluator1.evaluate(s1);
        evaluator1.evaluate(s2);
        evaluator1.evaluate(s3);
        evaluator1.evaluate(s4);
    }
}