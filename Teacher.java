public class Teacher extends Person {
    String subject;

    // constructor
    public Teacher(String firstName, String lastName, String gender, int age,
                   double weight, double height, String ethnicGroup, String religion,
                   String subject) {

        super(firstName, lastName, gender, age, weight, height, ethnicGroup, religion);

        this.subject = subject;
    }

    // additional teacher method
    public void teachClass() {
        System.out.println(firstName + " is teaching " + subject + ".");
    }

    @Override
    public void displaydata() {
        super.displaydata();

        System.out.println("\n--- Teacher Information ---");
        System.out.println("Subject: " + subject);
    }
}