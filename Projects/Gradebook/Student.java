package Projects.Gradebook;

import java.util.ArrayList;

public class Student {
    String name;
    double PASSING_GRADE = 70.00;
    ArrayList<Double> grades = new ArrayList<>();

    // constructor to initialize student
    public Student(String studentName){
        this.name = studentName;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade){
        if (grade >=0 && grade <=100){
            grades.add(grade);
        }
        else{
            System.out.println("Invalid grade: " + grade + " it must be between 0 and 100.");
        }
    }

    // this method will return avg of all grades
    public double aveGrades(){
        if (grades.isEmpty()) return 0.0;
        double total = 0;
        for (double grade: grades){
            total = total + grade;
        }
        return total / grades.size();
    }

    // this method will return maximum of grades
    public double maxGrades(){
        grades.sort(null);
        return grades.getLast();
    }

    // this method will return minium of grades
    public double minGrades(){
        grades.sort(null);
        return grades.getFirst();
    }

    // this method will check if student is passed or not
    public String hasPassed(){
        return aveGrades() >= PASSING_GRADE? "passed" : "failed";
    }

    // this method will display student summary
    public void studentSummary(){
        System.out.println("Student Name : " + name);
        System.out.println("Grades : " + grades);
        System.out.println("avgerage grades : " + aveGrades());
        System.out.println("maximum grades : " + maxGrades());
        System.out.println("minimum grades : " + minGrades());
        System.out.println("has passed? : " + hasPassed());
        System.out.println("-----------------------------------------------");
    }


    
}
