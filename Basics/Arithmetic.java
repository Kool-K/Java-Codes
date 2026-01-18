import java.util.Scanner;
public class Arithmetic {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 numbers");
        float a ;
        float b;
        a=sc.nextFloat();
        b=sc.nextFloat();

        System.out.println("The addition is "+ (a+b));
        System.out.println("The subtraction is "+ (a-b));
        System.out.println("The product is "+ (a*b));
        System.out.println("The division is "+ (a/b));
        System.out.println("The power of a raised to b is "+Math.pow((int)a,(int)b));
        // In modulus the sign of the modulus answer is same as the sign of the numerator/dividend which is a here
        // it is just like c cpp but not like python
        System.out.println("The modulo is "+ (a%b));
    }

};
