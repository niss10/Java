import java.util.ArrayList;

public class Collections {
    public static void main(String[] args) {

        // Array example
        int[] grades = new int[4];

        // adding grades to array
        grades[0] = 90;
        grades[1] = 100;
        grades[2] = 95;

        // we can directly also initialize
        String[] subjects = {"DBMS", "DSA", "TOC"};

        // creating array using ArryList (it is dynamic array we don't need to configure it's size)
        ArrayList<String> students= new ArrayList<>();

        // adding element in students array
        students.add("Nisarg");
        students.add("Patel");

        
        // accessing grades and subjects through for loop
        for (int i = 0; i < subjects.length; i++) {
            System.out.println("Student " + students.get(0) + " got " + grades[i] + " in " + subjects[i]);
        }
        
    }
}
