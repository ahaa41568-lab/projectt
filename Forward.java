public class Forward extends Player implements Scorable {
    private int goals; 

    public Forward(String name, int age, int number) {
        super(name, age, number); 
    }

    @Override
    public void showRole() {
        System.out.println("Role: Forward - Main objective is scoring.");
    }

    @Override
    public void training() {
        System.out.println("Forward is practicing shooting drills.");
    }

    @Override
    public void scoreGoal() {
        goals++;
        System.out.println(name + " scored! Total: " + goals);
    }
}