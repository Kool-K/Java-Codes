import java.util.Scanner;
public class Sphere {
    public static void main(String args[])
    {
        System.out.println("Enter the radius of the sphere");
        Scanner sc=new Scanner(System.in);
        int radius=sc.nextInt();

        // for accurate results of calc we did (float)4 or 4.0 so div is correct
        double v=(4.0/3)*Math.PI*(Math.pow(radius,3));
        double ar=4*Math.PI*radius*radius;

        System.out.println("The volume and the surface are of the sphere is: "+v+" "+ar);
    }

}
