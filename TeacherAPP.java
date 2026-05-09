public class TeacherAPP {
    public static void main(String[] args) {

        Person[] people = new Person[4];

        people[0] = new Teacher("Desiree", "Smith", "Female", 43,
                150, 65, "N/A", "N/A", "Computer Science");

        people[1] = new Student("Jim", "Miles", "Male", 23,
                180, 70, "N/A", "N/A",
                "Cybersecurity", "Senior", "jim.miles@student.edu");

        people[2] = new Person("Kyle", "Ortman", "Male", 33,
                175, 71, "N/A", "N/A");

        people[3] = new Person("Kevin", "Durant", "Male", 31,
                240, 82, "N/A", "N/A");

        System.out.println("    People List    ");

        for (int i = 0; i < people.length; i++) {
            System.out.print("Person " + (i + 1) + ": ");
            System.out.print(people[i].firstName + " " + people[i].lastName);
            System.out.print(", age " + people[i].age);

            if (people[i] instanceof Teacher) {
                System.out.print(", teacher");
            } 
            else if (people[i] instanceof Student) {
                System.out.print(", student");
            }

            System.out.println();
        }

        System.out.println("\n   Activity Examples    ");

        ((Teacher) people[0]).teachClass();
        ((Student) people[1]).goToClass();
    }
}