
public class ControlFlow {
    public static void main(String[] args) {
        int age = 12;

        // if else statement
        if (age >= 18) {
            System.out.println("You can vote!");
        }
        else if (age >= 16){
            System.out.println("You can drive!");
        }
        else{
            System.out.println("Sorry Kid, You can not Drive or Vote");
        }

        // For loop example
        System.out.println("Counting to 3 using for loop");
        for(int i = 0; i<=3; i++){
            System.out.println("Number is = " + i);
        }

        // While loop example
        System.out.println("Counting down from 3 using while loop");
        int count = 3;
        while (count > 0) {
            System.out.println("Number is = " + count);
            count--;
        }
    }
}
