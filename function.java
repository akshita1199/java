import java.util.*;
public class function {
    // public static void printMyName(String name){
    //     System.out.println(name);
    //     return;
    // }
        // que 1
        // public static int calculateSum(int a,int b){
        //     int sum=a+b;
        //     return sum;
        // }

        // que 2
        // public static int calculateProduct(int a, int b){
        //     int sum = a*b;
        //     return sum;
        // }

        // que 3
        public static void printFactorial(int num){
            if(num<0){
                System.out.println("Invalid number");
                return;
            }
            // loop
            int factorial = 1;
            for(int i=num; i>=1; i--){
                factorial = factorial * i;
            }
             System.out.println(factorial);
            return ;
        }
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        // System.out.println("Enter name : ");
        // String name = sc.next();
        // printMyName(name);   // call to function

        // que  1 /*
        // Make a function to add 2 numbers and return the sum. */
        // System.out.println("enter a :");
        // int a = sc.nextInt();
        // System.out.println("enter b :");
        // int b = sc.nextInt();

        // int sum = calculateSum(a, b);  // call to function
        // System.out.println("total = "+ sum);

        // que 2 /*
        // Make a function to multiply 2 numbers and return the product.*/
        // System.out.println("enter a :");
        //  int a = sc.nextInt();
        //  System.out.println("enter b :");
        //  int b = sc.nextInt();

        // int sum = calculateProduct(a, b); // call to function
        // System.out.println("Total = "+ sum);

        // method 2
        // System.out.println("Total = "+ calculateProduct(a, b));

        // que 3 /*
        // Find the Factorial of a number. */
         System.out.println("enter num :");
         int num = sc.nextInt();

        System.out.println("total of factorial");
         printFactorial(num); // call to function
        sc.close();
    }
    
}
