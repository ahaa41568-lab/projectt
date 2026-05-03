public class Midfielder extends Player {
    public Midfielder(String name, int age, int number) {
        super(name, age, number);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Midfielder - Controlling the game.");
    }

    @Override
    public void training() {
        System.out.println("Midfielder is practicing passing and vision.");
    }
}