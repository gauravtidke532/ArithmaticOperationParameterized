import java.util.Scanner;

public class ArithmaticFormalAndActual {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);  // Create Scanner object
        System.out.println("main start");
        System.out.println("Enter first number: ");
        int num1 = s.nextInt();  // Read first number
        System.out.println("Enter second number: ");
        int num2 = s.nextInt();  // Read second number

        add(num1, num2);  // Call add method with user input
        sub(num1, num2);  // Call sub method with user input
        mul(num1, num2);  // Call mul method with user input
        div(num1, num2);  // Call div method with user input
        System.out.println("main end");
        s.close();  // Close the Scanner
    }

    public static void add(int a, int b)    
    {
        int res = a + b;
        System.out.println("Sum: " + res);
    }
    public static void sub(int a, int b)
    {
        int res = a - b;
        System.out.println("sub: "+ res);
    }
    public static void mul(int a, int b)
    {
        int res = a*b;
        System.out.println("mul :"+ res);
    }
    public static void div(int a, int b)
    {
        int res = a/b;
        System.out.println("div: "+ res);
    }
}
