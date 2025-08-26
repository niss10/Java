
public class Methods {

    // Method to print Hello Name
    public static void sayHello(String name){ // void means no return, so no return statement required
        System.out.println("Hello " + name + "!");
    }

    // Method will return square of number
    public static int square(int num){ // int means methods will return int value, it must have return statement
        return num*num;
    }

    // Method will return doubled of number
    public static int doubleNumber(int num){
        return 2*num;
    }

    // This is special method program will start from here
    public static void main(String[] args) {

        // Calling methods
        sayHello("Nisarg");
        sayHello("Patel");

        int result = square(12);
        System.out.println(result);

        // using method in loop and print
        for (int i = 0; i < 3; i++) {
            System.out.println("double of " + i + " is " + doubleNumber(i));
        }
    }
}
