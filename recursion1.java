// import java.util.Scanner;

public class recursion1 {

    //que 1
    // public static void PrintNumber(int n){
    //    if(n==0){
    //         return;
    //     }
    //     System.out.println(n);
    //     PrintNumber(n-1);
    // } 

    //que 2
    //    public static void PrintNumber(int n){
    //    if(n==6){
    //         return;
    //     }
    //     System.out.println(n);
    //     PrintNumber(n+1);
    // } 

    // que 3
    // public static void PrintSum(int i, int n, int sum){
    //     if(i==n){
    //         sum+=i;
    //         System.out.println(sum);
    //         return;
    //     }
    //     sum+=i;
    //     PrintSum(i+1, n, sum);
    //     //return value i check
    //     System.out.println(i);
    // }

    //que 4
    // public static int calculatefactorial(int n){
    //     if(n==1||n==0){
    //         return 1;
    //     }
    //     int fact_num1 =calculatefactorial(n-1);
    //     int fact_n = n*fact_num1;
    //     return fact_n;
    // }

    //que 5
    // public static void Printfibo(int a, int b, int n){
    //     if(n==0){
    //         return;
    //     }
    //     int c= a+b;
    //     System.out.println(c);
    //     Printfibo(b, c, n-1);
    // }

    //que 6
    // public static int calcuPower(int x, int n){
    //     if(n==0){
    //         return 1;
    //     }
    //     if(x==0){
    //         return 0;
    //     }
    //     int xPownm1 =calcuPower(x, n-1);
    //     int xpown = x*xPownm1;
    //     return xpown;
    // }

    //que 7
    public static int calcuPower(int x, int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        //n is even
        if(n%2==0){
            return calcuPower(x, n/2)*calcuPower(x,n/2);
        }
        // n is odd
        else{
            return calcuPower(x, n/2)*calcuPower(x, n/2)*x;
        }

    }
    public static void main(String args[]){
        //que. 1  : print number from 5 to 1.
        //output  = 5 4 3 2 1 
    // int n=5;
    // PrintNumber(n);

    //que. 2 : print number from 1 to 5.
    //output = 1 2 3 4 5
    // int n=1;
    // PrintNumber(n);

    //que. 3 : print sum of n natural number.
    //output  = 15
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter i :");
    // int i = sc.nextInt();
    // System.out.println("Enter n :");
    // int n = sc.nextInt();
    // int sum =0;
    // PrintSum(i, n, sum);
    // sc.close();

    //que. 4  : print factorial of a number n.
    //output = n=5  =120

    // int n=5;
    // int ans = calculatefactorial(n);
    // System.out.println(ans);

    //que. 5 : print the fibonacci sequence till nth term.
    // output = a=0, b=1 ,n =7
    // int a=0;
    // int b=1;
    // System.out.println(a);
    // System.out.println(b);
    // int n=7;
    // Printfibo(a, b, n-2);

    //que. 6 : print x^n(stack height = n).
    // output x=2, n= 5 ans = 32
    // int x=2,n=5;
    // int ans = calcuPower(x,n);
    // System.out.println(ans);

    //que. 7 : print x^n(stack height = logn).
    //output x=2 n=5 ans =32
    int x=2,n=5;
    int ans = calcuPower(x, n);
    System.out.println(ans);
}


    
}
