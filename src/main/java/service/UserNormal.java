public class UserNormal extends Person {
    private String firstName;
    private String lastName;
    private String email;

    public UserNormal(String id, String firstName, String lastName, String email) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + firstName + " " + lastName + ", Email: " + email);
    }
}