package decorator;

public class InfraredVision extends StudentDecorator{

    public InfraredVision (Student student){
        super(student);
    }

    @Override
    public String getAbilities() {
        return student.getAbilities() + ", който използва инфрачервено зрение";
    }
}
