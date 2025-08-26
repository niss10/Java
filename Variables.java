

public class Variables {
    public static void main(String[] args) {
        int year = 1999;
        String firstName = "Nisarg";
        String lastName = "Patel";
        double hourlyRate = 25.25;
        boolean isStudent = true;

        int age = 2025 - year;

        String sentance = firstName + " " + lastName + " is " + age + " year old in 2025 and he has " + hourlyRate + " rate to work";
        String question = "is he Student " + isStudent;

        System.out.println(sentance);
        System.out.println(question);

    }
}
