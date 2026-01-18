import java.util.Scanner;
class Evenodd {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.");
        int a = sc.nextInt();
        if (a % 2 == 0) {
            System.out.println("The no is even");
        } else {
            System.out.println("The no is odd");
        }
    }
}