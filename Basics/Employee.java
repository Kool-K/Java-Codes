import java.util.Scanner;
// if not java.lang we have to explicitly import other wise it's okay java.lang classes are already there

class Employee{
    private String ename,cname;
    private int eid, eage;
    private float esalary;
    Scanner sc=new Scanner(System.in);

    public void accept()
    {
        System.out.println("Enter employee name");
        ename=sc.next();

        System.out.println("Enter employee id");
        eid=sc.nextInt();

        System.out.println("Enter employee age");
        eage=sc.nextInt();

        System.out.println("Enter employee salary");
        esalary=sc.nextFloat();

        System.out.println("Enter employee company name");
        cname=sc.next();
    }

    public void display()
    {
        System.out.println("The id is "+eid);
        System.out.println("The name is "+ename);
        System.out.println("The age is "+eage);
        System.out.println("The salary is "+esalary);
        System.out.println("The company is "+ cname);
    }

    public static void main(String args[])
    {
        Employee s=new Employee();
        s.accept();
        s.display();
    }
}