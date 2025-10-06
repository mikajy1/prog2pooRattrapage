public class UserAnonyme extends Person {

    public UserAnonyme(String id) {
        super(id);
    }

    @Override
    public void displayInfo() {
        System.out.println("Anonymous ID: " + id);
    }
}