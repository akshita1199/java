public class problem4 {
    //problem no 97
    // public static void PrintHello(int n){
    //     if(n==0){
    //         return;
    //     }
    //     System.out.println("Hello");
    //     PrintHello(n-1);
    // }

    //problem no 98
    // public static void PrintNumber(int n){
    //     if(n==0){
    //         return;
    //     }
    //     //first print
    //     System.out.println(n);
    //     PrintNumber(n-1);
    //     //second print
    //     System.out.println(n);
    //     }

    //problem no 99
    // public static int  calculateSum(int n){
    //     if(n==0){
    //         return 0;
    //     }

    //     return n + calculateSum(n-1);
    // }

    //problem no 100
    // public static int calculatefactorial(int n){
    //     if(n==1){
    //         return 1;
    //     }
    //     return n * calculatefactorial(n-1);
    // }

    //problem no 101
    // public static void Printfibinacci(int a,int b,int n){
    //     if(n==0){
    //         return ;
    //     }
    // int c=a+b;
    // System.out.println(c);
    // Printfibinacci(b,c,n-1);
        
    //     }

    //problem no 102
    public static int CountDigit(int n){
        if(n==0){
            return 0;
        }
         return 1+CountDigit(n/10);
    }

    public static void main(String args[]){
        //problem no 97
        /*
        Print "HEllo" n times using recursion.
        */
    //    int n=5;
    //    PrintHello(n);

    //problem no 98
    /*
    print numbers from n down to 1, then from 1 up to n.
    */
        // int n=5;
        // PrintNumber(n);

    //problem no 99
    /*
    Print sum of first n natural numbers using recrsion.
    */
//    int n=5;
//   int ans = calculateSum(n);
//   System.out.println(ans);


//problem no 100
/*
Find factorial of a number using recursion.
*/
// int n=5;
// int ans = calculatefactorial(n);
// System.out.println(ans);

//problem no 101
/*
fibonacci series using recrsion.
*/
// int a =0,b=1;
// System.out.println(a);
// System.out.println(b);
// int n=7;
// Printfibinacci(a,b,n-2);
    
//problem no 102
/*
Count the number of digits using recrsion.
*/
int n= 12345;
int ans = CountDigit(n);
System.out.println(ans);
}


}
