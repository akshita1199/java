// import java.util.*;
public class problem2 {
    public static void main(String args[]){
       
       //operators
        // problem no 73
/*
Take two numbers as input and print their sum, difference, product, quotient and remainder.
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter First number :");
// int a = sc.nextInt();
// System.out.println("Enter second number :");
// int b = sc.nextInt();

// System.out.println("sum = "+(a+b));
// System.out.println("difference ="+(a-b));
// System.out.println("product = "+(a*b));
// System.out.println("quotient = "+(a/b));
// System.out.println("remainder = "+(a%b));
// sc.close();

//problem no 74
/*
Print the output without running it first, then check:
int a = 7;
int b = a++ + ++a;           b=7 a=8  (a++=8  ++a(8+1=9))
System.out.println(a + " " + b);
                    7+   (a++(8)++a(9)a =9) 9 =16              
*/
// int a=7;
// int b = a++ + ++a;
// System.out.println(a+" "+b);


//problem no 75
/*
Take a number and print its last digit using %.
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter number :");
// int n = sc.nextInt();

// int lastdigit = n%10;
// System.out.println("LastDigit ="+lastdigit);
// sc.close();

//problem no 76
/*Check if a year is a leap year: divisible by 4 and not by 100, or divisible by 400.
 */
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter year :");
// int year = sc.nextInt();

// if(year%400==0 || (year%4==0 && year%100!=0)){
// System.out.println("Leap year");
// }
// else{
//     System.out.println("Not Leap year");
// }
// sc.close();

//problem no 77
/*
Swap two numbers using a third variable, then try it without one (hint: + and -).
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter first number :");
// int a = sc.nextInt();
// System.out.println("Enter second number :");
// int b = sc.nextInt();

// int temp =a;
// a=b;
// b=temp;


// System.out.println("Swap =");
// System.out.println("a = "+a);
// System.out.println("b = "+b);

// sc.close();
        //bit manipulation
        //problem no 78
        /*
        Ckeck if a number is power of 2 or not.
        */
    //    Scanner sc =new Scanner(System.in);
    //    System.out.println("Enter number :");
    //    int n =sc.nextInt();
       
    //    if(n>0&&(n&(n-1))==0){
    //     System.out.println("power of 2");
    //    }
    //    else{
    //     System.out.println("Not power of 2");
    //    }
    //    sc.close();

    //problem no 79
    /*
    Toggle a bit at position = pos in number n (XOR = Toggle)
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter number :");
//    int n = sc.nextInt();
//    System.out.println("Enter pos :");
//    int pos = sc.nextInt();
//    int bitMask = 1<<pos;
   
//    int newNumber = bitMask^n;
//    System.out.println("newNumber ="+ newNumber);
//    sc.close();

//problem no 80
/*
Count the number of 1's in binary reprensentation
*/

// Scanner sc = new Scanner(System.in);
// System.out.println("Enter number :");
// int n = sc.nextInt();

// int count = 0;
// while(n>0){
//     if((n&1)==1){
//         count++;
//     }
//     n=n>>1;
// }
// System.out.println("Number of 1's ="+count);
// sc.close();


//problem no 81
/*
Decimal to binary & binary to Decimal
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter decimal number : ");
// int n = sc.nextInt();

// int binary[] = new int [32];
// int i=0;
// while(n>0){
//     binary[i]=n%2;
//     n=n/2;
//     i++;
// }

// System.out.print("binary =");
// for(int j=i-1; j>=0; j--){
//     System.out.print(binary[j]);

// }

// System.out.println();
// System.out.println("Enter binary number :");
// int b = sc.nextInt();
// double decimal = 0;
// int power =0;
// while(b>0){
//     int LastDigit = b%10;
//     decimal = decimal+(LastDigit*Math.pow(2,power));
//     power++;
//     b = b/10;

// }
// System.out.println("Decimal = "+ decimal);
// sc.close();


//problem no 82
/*
Write 10, 12 and 15 in binary on paper.
10=1010
12 = 1100
15 =1111
*/

//problem no 83
/*
Without running, find 10 & 12, 10 | 12 and 10 ^ 12. Then check with code.

*/
// int a=10;
// int b = 12;
// System.out.println(a&b);
// System.out.println(a|b);
// System.out.println(a^b);


//problem no 84
/*
Check if a number is even or odd using &.
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter number :");
// int n = sc.nextInt();
// if((n&1)==0){
//     System.out.println("EVEN");
// }
// else{
//     System.out.println("ODD");
// }

// sc.close();

//problem no 85
/*
Write functions getBit, setBit and clearBit that each take (n, i).
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter n :");
// int n = sc.nextInt();
// int pos = sc.nextInt();

// int bitMask = 1<<pos;

// //getbit
// if((bitMask & n)==0){
//     System.out.println("zero");
// }
// else{
//     System.out.println("one");
// }

// //setbit

// int newNumber = bitMask | n;
// System.out.println("newNumber ="+ newNumber);

// //clearbit
// int notBitMask = ~(bitMask);
// int newnumber = notBitMask & n;
// System.out.println("newNumber ="+ newnumber);
// sc.close();


//problem no 86
/*
Bonus: in {2, 3, 5, 3, 2}, every number appears twice except one. Find it using ^ (hint: x ^ x = 0).
*/
int arr[]={2,3,5,3,2};
int unique =0;
for(int i=0; i<arr.length; i++){
    unique=unique^arr[i];

}
System.out.println("unique number = "+ unique);

}
}
