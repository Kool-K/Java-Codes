import java.util.Scanner;

class AcceptArray {
    public static void main(String args[]) {
        
        System.out.println("How many values in the array");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter nos one by one");

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nThe nos using for each loop are");
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
};