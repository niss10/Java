
/*
        new Student() creates a new object from the Student class.
        Fields (e.g., name, age) store data for each object.
        Use the dot operator (.) to access fields or methods (e.g., student1.name).
        Each object has its own copy of the fields (e.g., student1.name is separate from student2.name).
*/
public class Student{

    // Variables
    String name;
    int age;
    double grade;


    // Constructor
    public Student(String studentName, int studentAge, double studentGrade){
        name = studentName;
        age = studentAge;
        grade = studentGrade;
    }

    // method that will return passed or failed based on grade
    public String hasPassed(double grade){
        return grade >= 70? "passed" : "failed"; 
    }

    // method to display info of student
    public void displayInfo(){
        System.out.println("Student " + name + " aged " + age + " has grade " + grade + " means he is " + hasPassed(grade));
    }

    // main method from where code will start executing
    public static void main(String[] args) {
        Student s1 = new Student("nisarg", 25, 95.90);
        Student s2 = new Student("patel", 26, 55);
        s1.displayInfo();
        s2.displayInfo();
    }
}
