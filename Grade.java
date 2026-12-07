public class Grade {
    char grade;

    public static void main(String[] args) {

        char grade = 100;
        if (grade >= 90 && grade <= 100) {
            System.out.println("A");
        } else if (grade >= 80 && grade <= 89) {
            System.out.println("B");
        } else if (grade >= 70 && grade <= 79) {
            System.out.println("C");
        } else if (grade >= 60 && grade <= 69) {
            System.out.println("D");
        } else if (grade >= 0 && grade <= 59) {
            System.out.println("F");
        } else {
            System.out.println("Invalid grade");
        }
        ;
    }

}
