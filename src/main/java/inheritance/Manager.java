package inheritance;

public class Manager extends Employee implements Interviewer, Trainable {

    private int teamSize;

    public Manager(String name) {
        super(name);
    }

    public void reportProjectStatus() {
    }

    @Override
    public void conductInterview() {
        System.out.println("Manager: conductInterview()");
    }

    @Override
    public void attendTraining() {
        System.out.println("Manager: attendTraining()");
    }

    @Override
    public String print() {
        return ("I am " + this);
    }

}
