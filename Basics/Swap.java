import java.util.Scanner;

public class Swap {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 nos to swap a and b in that order");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c;
        c = a;
        a = b;
        b = c;
        System.out.println("The values of a and b after swap are:" + a + " " + b);

        System.out.println("The values are going to org now without third variables");
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("The values of a and b after re-swap are:" + a + " " + b);

        System.out.println("Finding square root of a");
        System.out.println("Value of a before taking sqrt: " + a);

        double s = Math.sqrt(a);
        // Math class is present in java.lang
        // Math class has a static member function as sqrt
        // it returns answer in double data type
        // static aslya mule it can directly be called with classname.fn_name();
        System.out.println("The square root of a is:" + s);

    }
}
