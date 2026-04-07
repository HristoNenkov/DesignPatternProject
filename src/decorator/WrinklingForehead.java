package decorator;

public class WrinklingForehead extends StudentDecorator{

  public WrinklingForehead(Student student) {
        super(student);
    }

    @Override
    public String getAbilities() {
        return student.getAbilities() + ", който използва збръчкване на челото";
    }
}
