public class Name {
    String firstName = "Adrianne";
    String lastName = "Salazar";
    String FullName = firstName + " " + lastName;
    int age;

    public static void main(String[] args) {
        Name name1 = new Name();
        name1.firstName = "Juan";
        name1.lastName = "Dela Cruz";
        name1.FullName = name1.firstName + " " + name1.lastName; // you need to concatenate the first and last name
                                                                 // inside this block to get the full name
        // System.out.println("First Name: " + name1.firstName);
        // System.out.println("Last Name: " + name1.lastName);
        // 1System.out.println("Full Name: " + name1.FullName);

    }
}

