import java.util.Scanner;
public class Salary {
    public static void main(String args[])
    {
        System.out.println("Enter the basic salary of employee");
        Scanner sc=new Scanner(System.in);
        double bas_sal= sc.nextDouble();


        // HRA house rent allowance 10 percent of bas_sal
        // DA is 25% of basic sal dearness allowance

        double net_sal=bas_sal+0.1*bas_sal+0.25*bas_sal;

        // gross_sal is net_Sal+pf provident fund which here is 2000
        // declaration of constant is done using final keyword always
        final double pf=2000;
        double gross_sal=net_sal+pf;
        System.out.println("The gross salary of the employee is "+gross_sal+" The net salary is:"+net_sal);
    }
}
