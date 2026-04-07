package decorator;

public class Telepathy extends StudentDecorator{

    public Telepathy (Student student){
        super(student);
    }

    @Override
    public String getAbilities() {
        return student.getAbilities() + ", който изпозваше телепатия";
    }
}
