package inheritance;

public class Manager extends Employee implements Interviewer, Trainable {

    private int teamSize;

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

class Foo {
    public static void main(String rags[]) {
        Interviewer m = new Manager();
        m.submitInterviewStatus();
    }
}
