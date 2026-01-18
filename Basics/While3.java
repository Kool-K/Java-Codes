import java.util.Scanner;
public class While3
{
    public static void main(String[] args) {
        System.out.println("enter number:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();

        
        if(a==1)
        {
            System.out.println("neither prime nor composite");
        }

        else 
        {
            int i=1,cnt=0;
            while(i<=a)
            {
                if(a%i==0)
                {//means a is divisible by i
                    cnt++;

                }
                i++;
            }
            if(cnt==2)
            {
                System.out.println("prime number");
            }

            else 
            {
                System.out.println("composite number");
            }
        }
    }    
}