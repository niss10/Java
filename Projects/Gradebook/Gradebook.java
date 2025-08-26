package Projects.Gradebook;

import java.util.ArrayList;
public class Gradebook {

    // this method will return class average
    public static double classAvg(ArrayList<Student> students){
        if (students.isEmpty()) return 0.0;
        double total = 0;
        for (Student student: students) {
            total = total + student.aveGrades();
        }

        return total / students.size();
    }

    // method will display student summary and it is static because it class method
    public static void displayStudentsSummary(ArrayList<Student> students){
        System.out.println("Gradebook summary");
        System.out.println("-----------------------------------------------");
        for (Student student: students) {
            student.studentSummary();
        }
        System.out.println("-------------------");
        System.out.println("Class Average: " + classAvg(students));
        System.out.println("-------------------");

    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        // creating students
        Student nisarg = new Student("Nisarg");
        nisarg.addGrade(100.00);        
        nisarg.addGrade(80.90);        
        nisarg.addGrade(90.90);        
        nisarg.addGrade(95.93);        
        nisarg.addGrade(100.00);
        students.add(nisarg);
        
        Student patel = new Student("Patel");
        patel.addGrade(50.00);        
        patel.addGrade(80.90);        
        patel.addGrade(70.90);        
        patel.addGrade(55.93);        
        patel.addGrade(90.00);
        students.add(patel);

        Student magan = new Student("Magan");
        magan.addGrade(70.00);        
        magan.addGrade(80.90);        
        magan.addGrade(90.90);        
        magan.addGrade(95.93);        
        magan.addGrade(100.00);
        students.add(magan);

        // display student grades
        displayStudentsSummary(students);


    }
}
