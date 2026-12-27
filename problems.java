import java.util.Scanner;


public class problems {
    //function
    // problem no 28
    // public static boolean prime(int n){
    //     if(n<=1){
    //         return false;
    //     }
    //     for(int i=2; i<n; i++){
    //         if(n%i==0){
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // problem no 29
    // public static boolean EvenOrOdd(int n){
    //     if(n%2==0){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
    // }

    // problem no 30
    // public static void Table(int n){
    //     for(int i=1; i<=10; i++){
    //         System.out.println(n +"*"+i+"="+(n*i));
    //     }
    
    // }

    // problem no 31
    // public static int AverageOfNumber(int a,int b, int c){
    //     int sum =(a + b +c)/3;
    //     return sum;

    // }

    // problem no 32
    // public static void OddNumberSum(int n){
    //     int sum =0;
    //     for(int i=1; i<=n; i++){
    //     if(i%2!=0){
    //         sum = sum +i;
    //     }
    // }
    // System.out.println("Sum of Odd Number = "+ sum);
    // }

    // problem no 33
    // public static int greaterNumber(int a ,int b){
    //     if(a>b){
    //         return a;
    //     }
    //     else{
    //         return b;
    //     }
    // } 

    // problem no 34
    // public static double circumference(double r){
    //     double c = 2 * 3.14 * r;
    //     return c;
    // }

    // problem no 35
    // public static boolean EligibleToVote(int age){
    //     if(age>18){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
    // }

    // problem no 36
    // public static void Infiniteloop(){
    //     do{
    //         System.out.println("Hello world");
    //     }
    //     while(true);
    // }

    // problem no 37
    // public static void CountNumbers(){
    //     Scanner sc = new Scanner(System.in);
    //     int positive = 0;
    //     int negative = 0;
    //     int zero = 0;
    //     char choice;

    //     do{
    //         System.out.println("Enter Number :");
    //         int num = sc.nextInt();

    //         if(num>0){
    //             positive++;
    //         }
    //         else if(num<0){
    //             negative++;
    //         }
    //         else{
    //             zero++;
    //         }
    //         System.out.println("Do you want to Continue? (YES/NO) : ");
    //         choice =sc.next().charAt(0);
    //     }
    //     while(choice =='Y' || choice =='y');
    //     System.out.println("Positive numbers = "+ positive);
    //     System.out.println("Negative Number  = "+ negative);
    //     System.out.println("Zero = " + zero);
    //     sc.close();
    // }

    // problem no 38
    // public static int Power(int x,int n){
    //     int result = 1;
    //     for(int i=1; i<=n; i++){
    //         result = result*x;
    //     }
    //     return result; 
    // }

    // problem no 39
    // public static int GrastestCommonDivisor(int a, int b){
    //     int gcd =1;
    //     for(int i=1; i<=a&&i<=b; i++){
    //         if(a%i==0 && b%i==0){
    //             gcd=i;
    //         }
    //     }
    //     return gcd;
    // }

    // problem no 40
    // public static void fibonacciseries(int n){
    //     int a=0;
    //     int b=1;

    //     for(int i=1; i<=n; i++){
    //         System.out.println(a+" ");
    //         int next = a+b;
    //         a=b;
    //         b = next;
    //     }
    // }

    //problem no 41
    // public static void printTable(int n){
    //     for(int i=1; i<=10; i++){
    //         System.out.println(n +"*"+i +"="+(n*i));
    //     }
    // }

    // problem no 42
    // public static int printsquare(int n){
    //     return n*n;
    //         }

    //problem no 43
    // public static boolean isEven(int num){
    //     if(num%2==0){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
    // }

    //problem no 44
    // public static void factorial(int num){
    //     int factorial =1;
    //     for(int i=1; i<=num; i++){
    //         factorial = factorial*i;
    //     }
    //     System.out.println(factorial);
    // }

    //problem no 45
    // public static boolean isprime(int num){
        
    //     if(num<=2){
    //         return false;
    //     }
    //     for(int i=2;i*i<=num; i++){
    //     if(num%i==0){
    //         return false;
    //     }
    // }
    //     return true;
    // }

    // problem no 46
    // public static double isAverage(int a, int b, int c){
    //     double sum = (a+b+c)/3;
    //     return sum;
    // }
        


    public static void main(String[] args) {
     //problem no 1
     /*
     try to declare meaningful variables of each type.Eg. - a variable named age should be a numeric type (int or float) not byte.
     */   
//     int age = 25;
//     float height = 5.4f;
//     double salary = 25000.50;
//     char grade = 'A';
//     boolean isStudent = true;
//     byte temperature = 30;
//     short year = 2026;
//     long mobileNumber = 7825607256L;

//     System.out.println(age);
//     System.out.println(height);
//     System.out.println(salary);
//     System.out.println(grade);
//     System.out.println(isStudent);
//     System.out.println(temperature);
//     System.out.println(year);
//     System.out.println(mobileNumber);

//     //problem no 2
//     /*
//     Make a program that takes the radius of a circle as input, calculates its radius and area and print it as output to the user.
//     */
//    Scanner sc = new Scanner(System.in);
//    double radius;
//    double area;

//    System.out.print("Enter radius = ");
//    radius =sc.nextDouble();

//    area = Math.PI *radius*radius;

//    System.out.println("radius = "+ radius);  //5
//    System.out.println("area of circle = " + area);   //78.53981633974483
//    sc.close(); 

   //problem no 3
   /*
   Make a program that print the table of a number that is input by the user.
   */


//    Scanner sc = new Scanner(System.in);
//    System.out.print("Enter number :");
//    int number =sc.nextInt();
//    System.out.println(number +"* 1 = " + (number*1));
//    System.out.println(number +"* 2 = " + (number*2));
//    System.out.println(number +"* 3 = " + (number*3));
//    System.out.println(number +"* 4 = " + (number*4));
//    System.out.println(number +"* 5 = " + (number*5));
//    System.out.println(number +"* 6 = " + (number*6));
//    System.out.println(number +"* 7 = " + (number*7));
//    System.out.println(number +"* 8 = " + (number*8));
//    System.out.println(number +"* 9 = " + (number*9));
//    System.out.println(number +"* 10 = " + (number*10));
//    sc.close();

   //problem no 4
   /*
   Take a product's price and quantity as input and print the total bill.
   */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter price : ");
    // double price = sc.nextDouble();
    // System.out.println("Enter quantity : ");
    // int quantity = sc.nextInt();

    // double Totalbill = price*quantity;

    // System.out.println("Total bill = "+ Totalbill);


    // sc.close();

    //condition 
    //problem no 5
    /*
    Make a calculator. Take 2 numbers (a & b) from the user and an operation as follows :
    1 : + (Addition) a+b
    2 : - (subtraction) a-b
    3 : * (multiplication) a*b
    4 : / (division) a/b
    5 : % (modulo or remainder) a%b
    calculate the result according to the operation given and display it to the user.

    // */
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter first number a : ");
    //     double a = sc.nextDouble();

    //     System.out.println("Enter second number b :");
    //     double b = sc.nextDouble();

    //     System.out.println("1 : Addition (+)");
    //     System.out.println("2 : subtraction (-)");
    //     System.out.println("3 : multiplication (*)");
    //     System.out.println("4 : division (/)");
    //     System.out.println("5 : modulo (%)");
        
    //     System.out.println("Enter operatio : (case 1 to 5)");
    //     int op = sc.nextInt();
    //     switch(op){
    //         case 1 : System.out.println("Result = "+(a+b));
    //         break;
    //         case 2 : System.out.println("Result = "+(a-b));
    //         break;
    //         case 3 : System.out.println("Result = "+(a*b));
    //         break;
    //         case 4 :
    //         if(b!=0){
    //             System.out.println("Result = "+(a/b));
    //         }
    //         else{
    //             System.out.println("Cannot divide by zero");
    //         }
    //         break;
    //         case 5 :
    //         if(b!=0){
    //             System.out.println("Result = "+(a%b));
    //         }
    //         else{
    //             System.out.println("Cannot find remainder with zero");
    //         }
    //         break;
    //         default : System.out.println("Invalid operation");
    //     }

    //     sc.close();

   
    //problem no 6
    /*
    Ask the user to enter the number of the month & print the name of the month. for eg. For '1' print 'January', '2' print 
    'February' & so on.
    */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter month number (1 to 12):");
    // int month = sc. nextInt();
    
    // switch (month){
    //     case 1 : System.out.println("January");
    //     break;
    //     case 2 : System.out.println("February");
    //     break;
    //     case 3 : System.out.println("March");
    //     break;
    //     case 4 : System.out.println("April");
    //     break;
    //     case 5 : System.out.println("May");
    //     break;
    //     case 6 : System.out.println("June");
    //     break;
    //     case 7 : System.out.println("July");
    //     break;
    //     case 8 : System.out.println("August");
    //     break;
    //     case 9 : System.out.println("September");
    //     break;
    //     case 10 : System.out.println("October");
    //     break;
    //     case 11 : System.out.println("November");
    //     break;
    //     case 12 : System.out.println("December");
    //     break;
    //     default : System.out.println("Invalid month number");
    // }
    // sc.close();

    // problem no 7
    /*
    Take a number as input and print whether it's even or odd (hint: num % 2 == 0).
    */
        //   Scanner sc = new Scanner(System.in);
        //   System.out.println("Enter number = ");
        //   int number = sc.nextInt();

        //   if(number%2==0){
        //     System.out.println("Even");
        //   }
        //   else{
        //     System.out.println("Odd");
        //   }
        //   sc.close();

        //problem no 8
        /*
        Take a number and print positive, negative or zero.
        */
    //          Scanner sc = new Scanner(System.in);
    //          System.out.println("Enter the number : ");
             
    //          int number = sc.nextInt();
             
    //          if(number>0){
    //             System.out.println("Positive Number");
    //          }
    //          else if(number<0){
    //             System.out.println("Nagative Number");
    //          }
    //          else{
    //             System.out.println("Zero");
    //          }
    //          sc.close();


        // problem no 9
        /*
        Take marks and print the grade using else if.
        */
            // Scanner sc = new Scanner (System.in);
            // System.out.println("Enter the marks :");
            // int marks = sc.nextInt();

            // if(marks>=90&& marks >=100){
            //     System.out.println("Grade A");
            // }
            // else if(marks>=80){
            //     System.out.println("Grade B");
            // }
            // else if(marks>=70){
            //     System.out.println("Grade C");
            // }
            // else if(marks>=60){
            //     System.out.println("Grade D");
            // }
            // else if(marks>=35){
            //     System.out.println("Grade E");
            // }
            // else if(marks>=0){
            //     System.out.println("Fail");
            // }
            // else{
            //     System.out.println("Invalid marks");
            // }

            // sc.close();


            //problem no 10
            /*
            find the largest of 3 number.
            */
        //    Scanner sc = new Scanner (System.in);
           
        //    System.out.println("Enter first number : ");
        //    int a = sc.nextInt();

        //    System.out.println("Enter second number :");
        //    int b = sc.nextInt();

        //    System.out.println("Enter third number :");
        //    int c = sc.nextInt();

        //    if(a>=b&&a>=c){
        //     System.out.println("Largest number ="+a);
        //    }
        //    else if(b>=a&&b>=c){
        //     System.out.println("Largest number ="+b);
        //    }
        //    else{
        //     System.out.println("Largest number ="+c);
        //    }
        //    sc.close();

        // problem no 11
        /*
        Make a calculator with switch: input two numbers and an operator + - * /, then print the answer. 
        (Read the operator with sc.next().charAt(0).)
        */

        // Scanner sc = new Scanner(System.in);
        

        // System.out.println("Enter first number : 'A'");
        // double A = sc.nextDouble();

        // System.out.println("enter second number : 'B'");
        // double B = sc.nextDouble();

        // System.out.println("Enter operator (+ , - , * , / :)");

        // char op = sc.next().charAt(0);

        // switch (op) {
        //     case '+' : System.out.println("Answer = "+(A+B));
        //     break;
        //     case '-' : System.out.println("Answer = "+(A-B));
        //     break;
        //     case '*' : System.out.println("Answer = "+(A*B));
        //     break;
        //     case '/' :
        //     if(B!=0){
        //         System.out.println("Answer = "+(A/B));
        //     }
        //     else{
        //         System.out.println("Cannot divide by zero");
        //     }        
        //     break;
        //     default : System.out.println("Invalid operator");
        // }
        // sc.close();

        //loop
        //problem no 12
        /*
        Print all even numbers till n.
        */
    //    Scanner sc = new Scanner (System.in);
    //    System.out.println("Enter n : ");
    //    int n = sc.nextInt();
    //    for(int i=0; i<=n; i++){
    //     if(i%2==0){
    //     System.out.println(i);
    //     }
    //    }
    //    sc.close();

    //problem no 13
    /*
    Make a menu driven program. the user can enter 2 numbers, either 1 or 0.
    if the user enters 1 then keep taking input from the user for a student's marks(out of 100).
    if they enter 0 then stop.
    Marks <=90  = print "This is Good"
    89>= Marks <= 60 = print "This is also Good"
    59>= Marks >= 0 = print "This is Good as well"
    Because marks don't matter but our effort does.
    (hint : use do-while loop but think & understand why) 
    */
        
    // Scanner sc = new Scanner(System.in);
    // int choice;
    // do{
    //     System.out.println("Enter 1 to continue or o to stop :");
    //     choice = sc.nextInt();

    //     if(choice==1){
    //         System.out.println("Enter the Marks :");
    //         int marks = sc.nextInt();

    //         if(marks>=90 && marks<=100){
    //             System.out.println("This is Good");
    //         }
    //         else if (marks>=60 && marks <=89){
    //             System.out.println("This is also Good");
    //         }
    //         else if(marks >=0 && marks <= 59){
    //             System.out.println("This is Good as well");
    //         }
    //         else{
    //             System.out.println("Invalid Marks");
    //         }
    //         System.out.println("Because marks don't matter but our effort does.");
    //     }
    // }
    //     while(choice==1);
    //     System.out.println("program stopped");
    
    // sc.close();

    //problem no 14
    /*
    print if a number is prime or not (input n from the user).
    */

    // Scanner sc = new Scanner (System.in);
    // System.out.println("Enter a number : ");
    // int n = sc.nextInt();
    // int count=0;
    // for(int i=1; i<=n; i++){
    //     if(n%i==0){
    //         count++;
    //     }
    // }
    // if(count==2){
    //     System.out.println("Prime Number");
    // }
    // else{
    //     System.out.println("Not Prime Number");
    // }
    // sc.close();

    //problem no 14
    /*
    Print numbers from 1 to 10 using a for loop.
    */
        // for(int i=1; i<=10; i++){
        //     System.out.println(i);
        // }
    // problem no 15
    /*
    Print numbers from 10 down to 1 (hint: i--).
    */
        // for(int i=10; i>=1; i--){
        //     System.out.println(i);
        // }

        //problem no 16
        /*
        Print the sum of numbers from 1 to n (n is input).
        */
    //    Scanner sc = new Scanner(System.in);
    //    int sum =0;
    //    System.out.println("Enter a n : ");
    //    int n = sc.nextInt();
    //    for(int i=0; i<=n; i++){
    //     sum = sum + i;
    //    }
    //    System.out.println(sum);
    //    sc.close();

       //problem no 17
       /*
       Print the multiplication table of a number (5 x 1 = 5 ...).
       */

    //    Scanner sc = new Scanner (System.in);
    //    System.out.println("Enter the n");
    //    int n = sc.nextInt();
    //    for(int i=1; i<=10; i++){
    //     System.out.println(n+"*"+i+"="+(n*i));
    //    }
       
    //    sc.close();

       //problem no 18
       /*
       Keep taking numbers as input until the user enters 0, then print their total (use while).
       */

    //    Scanner sc = new Scanner (System.in);
    //    int sum =0;
    //    int num;
    //     System.out.println("Enter a number : ");
    //     num = sc.nextInt();

    //     while(num!=0){
    //         sum =sum+num;
    //         System.out.println("Enter a number :");
    //         num = sc.nextInt();
    //     }
    //     System.out.println("Total sum = "+ sum);
    //    sc.close();

    // problem no 19
    /*
    Count the digits in a number like 12345 (hint: keep dividing by 10).
    */
        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter a number : ");
        // int n = sc.nextInt();

        // int count =0;
        // while(n!=0){
        //     n=n/10;
        //     count++;
        // }
        // System.out.println("Total digits = "+ count);
        // sc.close();

        // pattern
        //problem no 20
        /*print a solid rhombus  n=5
            *****
           *****
          *****
         *****
        *****
        */ 

        //  Scanner sc = new Scanner (System.in);
        // System.out.println("Enter a number : ");
        //  int n = sc.nextInt();
        //  for(int i=1; i<=n; i++){
        //     // space
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     // *
        //     for(int j=1; j<=n; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        //  }
        //  sc.close();

        //problem no 21
        /* print a number pyramid n=5
            1
           2 2
          3 3 3
         4 4 4 4
        5 5 5 5 5
         */

        //  Scanner sc = new Scanner (System.in);
        //  System.out.println("Enter a number : ");
        //  int n = sc.nextInt();
         
        //  for(int i=1; i<=n; i++){
        //     //space
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     // num (i) + space
        //     for(int j=1; j<=i; j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        //  }
        //  sc.close();

        //problem no 22
        /* print a palindromic number pyramid. n=5
            1
           212
          32121
         4321234
        543212345         
        */
        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter a number : ");
        //  int n = sc.nextInt();
         
        //  for(int i=1; i<=n; i++){
        //     // space
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //first part number
        //     for(int j=i; j>=1; j--){
        //         System.out.print(j);
        //     }
        //     // second part number
        //     for(int j=2; j<=i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        //  }
         
        //  sc.close();

        // problem no 23
        /* print a hollow butterfly  n=5
         *            *
         **          **
         * *        * *
         *   *    *   *
         *    * *     *
         *    * *     *
         *   *    *   *
         * *        * *
         **          **
         *            *
        // */

         
        //   Scanner sc = new Scanner (System.in);
        //   System.out.println("Enter a number : ");
        //   int n = sc.nextInt();
           
        //   // first part
        //   for(int i=1; i<=n; i++){
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         if(j==1 || j==i){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     // space print
        //     for(int j=1; j<=2*(n-i); j++){
        //         System.out.print(" ");
        //     }
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         if(j==1 || j==i){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        //   }
        //    // second part
        //   for(int i=n; i>=1; i--){
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         if(j==1 || j==i){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     // space print
        //     for(int j=1; j<=2*(n-i); j++){
        //         System.out.print(" ");
        //     }
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         if(j==1 || j==i){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        //   }

        //   sc.close();

        //problem no 24
        /* print a hollow rhombus n=5
           *****
          *   *
         *   *
        *   *
       ***** 
        */
    //    Scanner sc = new Scanner (System.in);
    //    System.out.println("Enter a number : ");
    //    int n = sc.nextInt();
       
    //    for(int i=1; i<=n; i++){
    //     //space print
    //     for(int j=1; j<=n-i; j++){
    //         System.out.print(" ");
    //     }
    //     // * + space print
    //     for(int j=1; j<=n; j++){
    //         if(i==1 ||j==1 || i==n || j==n){
    //             System.out.print("*");
    //         }
    //         else{
    //             System.out.print(" ");
    //         }
    //     }
    //     System.out.println();
    //    }
    //    sc.close();

    // problem no 25
    /*  print pascal's triangle. n=5
             1            
            1 1
           1 2 1
          1 3 3 1
         1 4 6 4 1
    */

    //   Scanner sc = new Scanner (System.in);
    //   System.out.println("Enter n : ");
    //   int n = sc.nextInt();
      
    //   for(int i=0; i<n; i++){
    //     //space print
    //     for(int j=1; j<=n-i; j++){
    //         System.out.print(" ");
    //     }
    //     //num + space print
    //     int num =1;
    //     for(int j=0; j<=i; j++){
    //         System.out.print(num + " ");
            
    //         num = num*(i-j)/(j+1);
    //     }

    //     System.out.println();
    //   }
    //   sc.close();

    // problem no 26
    /* print half pyramid. n=5
            1
          1   2
        1   2   3
     1    2    3  4
    1   2   3    4  5
    
    */

    // Scanner sc= new Scanner (System.in);
    // System.out.println("Enter n :");
    // int n = sc.nextInt();
    
    // for(int i=1; i<=n; i++){
    //     //space print
    //     for(int j=1; j<=n-i; j++){
    //         System.out.print(" ");
    //     }
    //     //num + space print
    //     int num = 1;
    //     for(int j=1; j<=i; j++){
    //         System.out.print(num+" ");
    //         num++;
    //     }
    //     System.out.println();
    // }
    //     sc.close();

    //problem no 27
    /* print inverted half pyramid. n=4
     1 1 1 1 
      2 2 2
       3 3
        4
    
    */
    //   Scanner sc = new Scanner(System.in);
    //   System.out.println("Enter n :");
    //   int n= sc.nextInt();

    //   for(int i=1; i<=n; i++){
    //     //space print
    //     for(int j=1; j<=i; j++){
    //         System.out.print(" ");
    //     }
    //     //num + space print
    //     for(int j=n; j>=i; j--){
    //         System.out.print(i+" ");
    //     }
    //         System.out.println();
    //   }
    //   sc.close();

    // function
    // problem no 28
    /*
    Make a function to check if a number is prime or not.
     */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter n : ");
    // int n= sc.nextInt();

    // if(prime(n)){
    //     System.out.println("Prime Number");
    // }
    // else{
    //     System.out.println("Not Prime Number");
    // }

    // sc.close();

    // problem no 29
    /*
    Make a function to check if a given number n is even or not.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter n :");
//    int n = sc.nextInt();

//    if(EvenOrOdd(n)){
//     System.out.println("Even number");
//    }
//    else{
//     System.out.println("Odd number");
//    }

//    sc.close();

    // problem no 30
    /*
    Make a function to print the table of a given number n.
    */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter n :");
    // int n = sc.nextInt();

    // System.out.println("Table of n : ");
    // Table(n);

    // sc.close();

    // problem no 31
    /*
    Enter 3 number from the user & make a function to print their average.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter First number(a) :");
//    int a = sc.nextInt();
//    System.out.println("Enter Second number(b) : ");
//    int b = sc.nextInt();
//    System.out.println("Enter Third number(c) : ");
//    int c = sc.nextInt();
//      int sum =AverageOfNumber(a, b, c);
//     System.out.println("average of number = " + sum );
   
//    sc.close();

// problem no 32
/*
Write a function to print the sum of all odd numbers from 1 to n.
*/
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter num :");
//    int n = sc.nextInt();

//    OddNumberSum(n);  //call to function
//     sc.close(); 

//problem no 33
/*
Write a function which takes 2 numbers and return the greater of those two.
*/
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter a :");
    // int a = sc.nextInt();
    // System.out.println("Enter b :");
    // int b = sc.nextInt();
    // int result = greaterNumber(a, b);
    // System.out.println("Greater number = "+ result);

    // sc.close();

    // problem no 34
    /*
    Write a function that takes in a radius as input and return if that circumference of a circle.
    */
        // Scanner sc = new Scanner(System.in);
        // System.out.println(" Enter r : ");
        // double r = sc.nextDouble();
        // double result = circumference(r); // call to function
        // System.out.println("Circle circumference = " + result);
        // sc.close();

        // problem no 35
        /*
        Write a function that takes in age as input and return if that person is eligible to vote or not. A person of Age > 18
        is  eligible to vote.
        */
    //    Scanner sc = new Scanner(System.in);
    //    System.out.println("Enter Age :");
    //    int age = sc.nextInt();
    //     if(EligibleToVote(age)){
    //     System.out.println("Eligible To Vote");
    //     }
    //     else{
    //         System.out.println("Not Eligible To Vote");
    //     }

    //    sc.close();

    // problem no 36
    /* 
    Write an infinite loop using do while condition.
    */
    // Infiniteloop(); //call to function
    
    // problem no 37
    /*
    Write a pragram to enter the number till the user wants and at the end it should display the count of positive , negative
    and zeros entered.
     */
    // CountNumbers();

    //problem no 38
    /*
    Two numbers entered by the user, X and n. Write a function to find the value of one number raised to the power of another
    i.e.x*n
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter x :");
//    int x = sc.nextInt();
//    System.out.println("Enter n :");
//    int n = sc.nextInt();

//    int ans = Power(x, n);
//    System.out.println("Answer = "+ ans);
//    sc.close();

    // problem no 39
    /*
    Write a function that calculates the Greatest common Divisor of 2 numbers.
    */
//    Scanner sc = new Scanner(System.in);
//     System.out.println("Enter a :");
//      int a = sc.nextInt();
//     System.out.println("Enter b :");
//     int b = sc.nextInt();

//     int result =GrastestCommonDivisor(a, b);
//     System.out.println("GCD ="+ result);
//     sc.close();  

// problem no 40
/*
Write a program to print fibonacci series of n terms where n is input by user : 0 1 1 2 3 5 8 13 21....
(in the fibonacci series, a number is the sum of previous 2 numbers that came before it.)
*/

    // Scanner sc = new Scanner(System.in);
    //  System.out.println("Enter n :");
    //   int n = sc.nextInt();

    //   fibonacciseries(n); //call to function
      
    //   sc.close(); 
    
    //problem no 41
    /*
    Write printTable(int n) that prints the multiplication table of n.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter n :");
//    int n = sc.nextInt(); 
//    printTable(n); //call to function
//    sc.close();

     //problem no 42
     /*
     Write int square(int n) that returns n * n.
     */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter n :");
    // int n=sc.nextInt();
    // System.out.println("n*n = "+printsquare(n));
    
    // sc.close();

    //problem no 43
    /*
    Write boolean isEven(int n) that returns true if n is even.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter num : ");
//    int num = sc.nextInt();

//    System.out.println("Even number = "+ isEven(num));
//    sc.close();

   // problem no 44
   /*
   Write int factorial(int n), for example 5! = 5 x 4 x 3 x 2 x 1 = 120.
   */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter n :");
    // int n = sc.nextInt();
    // System.out.println("Factorial = ");
    // factorial(n); //call to function
    

    // problem no 45
    /*
    Write boolean isPrime(int n), then use it to print all primes from 1 to 50.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter num :");
//     int num = sc.nextInt();
    
    
//     for(int i=1; i<=num; i++){
//         if(isprime(i)){
//             System.out.print(i+" ");
//         }
//     }
//     sc.close();

//problem no 46
/*
Write double average(int a, int b, int c).
*/
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter a :");
    // int a = sc.nextInt();
    // System.out.println("Enter b :");
    // int b = sc.nextInt();
    // System.out.println("Enter c :");
    // int c = sc.nextInt();

    // double sum =isAverage(a, b, c);
    // System.out.println("Average is = "+sum);

    // sc.close();
    


    // array  problem
    //problem no 47
    /*
    Take an array of names as input from the user and print them on the screen.
    */
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter Size :");
    // int size = sc.nextInt();
    // String name[]= new String[size];
    
    // //input
    // for(int i=0; i<size; i++){
    //     System.out.println("Enter name :");
    //     name[i] = sc.next();
    // }
    // //output
    // for(int i=0; i<name.length; i++){
    //     System.out.println("Name : "+ (i+1)+" " +"is : "+ name[i]);
    // }
    // sc.close();

    //problem no 48
    /*
    Find the maximum & minimum number in an array of integers.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter size : ");
//    int size = sc.nextInt();

//    int numbers[] = new int[size];

//    //input
//    System.out.println("Enter number :");
//    for (int i=0; i<size; i++){
//     numbers[i]=sc.nextInt();
//    }

//    int max = Integer.MIN_VALUE;
//    int min = Integer.MAX_VALUE;

//    for(int i=0; i<numbers.length; i++){
//         if(numbers[i]<min){
//             min= numbers[i];        
//         }
   
//         if(numbers[i]>max){
//             max=numbers[i];
//         }
//     }
//         System.out.println("Largest number is : "+ max);
//         System.out.println("Smallest number is : "+ min);
//    sc.close();

// problem no 49
/*
Take an array of numbers as input and check if it is an array sorted in ascending order.
E.g :{1,2,4,7} is sorted in ascending order.
     {3,4,6,2} is not sorted in ascending order.
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter size :");
// int size = sc.nextInt();

// int numbers[] = new int[size];
 
// //input
// System.out.println("Enter number :");
// for(int i=0; i<size; i++){
//     numbers[i]=sc.nextInt();
// }
// boolean isAscending = true;
// for(int i=0; i<numbers.length-1; i++){
//     if(numbers[i]>numbers[i+1]){
//         isAscending = false;
//     }
// }
// if(isAscending){
//     System.out.println("The array is sorted in ascending order");
// }
// else{
//     System.out.println("The array is not sorted in ascending order");
// }
// sc.close();

// twoDarray
//problem no 50
/*
print the spiral order matrix as output for a given matrix of numbers.
// */
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter rows :");
// int rows = sc.nextInt();
// System.out.println("Enter columns :");
// int cols = sc.nextInt();

// int numbers[][] = new int[rows][cols];

// //input
// for(int i=0; i<rows; i++){
//     for(int j=0; j<cols; j++){
//         numbers[i][j]=sc.nextInt();
//     }
// }
// int rowstart =0;
// int rowend =rows-1;
// int colstart =0;
// int colend =cols-1;
 
// //spiral order
// while(rowstart<=rowend && colstart<=colend){
//     //1.top row
//     for(int j=colstart; j<=colend; j++){
//         System.out.print(numbers[rowstart][j]+" ");
//     }
//     rowstart++;

//     //2.right column
//     for(int i=rowstart; i<=rowend; i++){
//         System.out.print(numbers[i][colend]+" ");
//     }
//     colend--;

//     //3.bottom row
//     if(rowstart<=rowend){
//         for(int j=colend; j>=colstart; j--){
//             System.out.print(numbers[rowend][j]+" ");
//         }
//         rowend--;

//     //4.left column
//     if(colstart<=colend){
//         for(int i=rowend; i>=rowstart; i--){
//             System.out.print(numbers[i][colstart]+" ");
//         }

//     }
//     colstart++;
//     }
// }

// sc.close();

//problem no 51
/*
for a given matrix of N*M, print its transpose.
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter rows :");
// int rows = sc.nextInt();
// System.out.println("Enter columns :");
// int cols = sc.nextInt();

// int numbers[][] = new int[rows][cols];

// //input
// for(int i=0; i<rows; i++){
//     for(int j=0; j<cols; j++){
//         numbers[i][j] = sc.nextInt();
//     }
// }
// //transforms
// for(int j=0; j<cols; j++){
//     for(int i=0; i<rows; i++){
//         System.out.print(numbers[i][j]+" ");
//     }
//     System.out.println();
// }

// sc.close();

//problem no 52
/*
Find the smallest number
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter size :");
// int size = sc.nextInt();
// int number[]=new int[size];
// //input
// System.out.println("Enter element : ");
// for(int i=0; i<size; i++){
//     number[i]=sc.nextInt();
// }
// int min = Integer.MAX_VALUE;

// //output
// for(int i=0; i<number.length; i++){
//     if(number[i]<min){
//         min=number[i];
//     }
   
// }
//  System.out.println("Smallest num = "+min);
// sc.close();

// problem no 53
/*
Count the even numbers
*/
// Scanner sc= new Scanner (System.in);
// System.out.println("Enter size : ");
// int size = sc.nextInt();
// int numbers[]=new int[size];
// //input
// System.out.println("Enter element :");
// for(int i=0; i<size; i++){
//     numbers[i]= sc.nextInt();
// }
//     int count =0;
//     for(int i=0; i<numbers.length; i++){
//         if(numbers[i]%2==0){
//             count++;
//         }
//     }
//     System.out.println("Total Even num :"+ count);
//     sc.close(); 

// problem no 54
/*
Search for a number and print its index, or -1 if it isn't there.
*/
// Scanner sc= new Scanner(System.in);
// System.out.println("Enter size :");
// int size = sc.nextInt();
// int numbers[]=new int[size];

// //input
// System.out.println("Enter element : ");
// for(int i=0; i<size; i++){
//     numbers[i]=sc.nextInt();
// }
// System.out.println("Enter x :");
// int x = sc.nextInt();
// //output
// for(int i=0; i<numbers.length; i++){
//     if(numbers[i]==x){
//         System.out.println("x index is ="+i);
//     }
// }
// sc.close();

//problem no 55
/*
Reverse an array
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter size : ");
// int size = sc.nextInt();
 
// int numbers[]=new int[size];
// //input
// System.out.println("Enter element :");
// for(int i=0; i<size; i++){
//     numbers[i]=sc.nextInt();
// }

//method 1
// //output
// for(int i=numbers.length-1; i>=0; i--){
//     System.out.print(numbers[i]+" ");
// }
// System.out.println();

//method 2
//output
// int start=0;
// int end = numbers.length-1;
// while(start<end){
//     int temp = numbers[start];
//     numbers[start]=numbers[end];
//     numbers[end]=temp;
//     start++;
//     end--;
// }
// System.out.println("Reversed array : ");
// for(int i=0; i<numbers.length; i++){
//     System.out.println(numbers[i]+" ");
// }
//  sc.close();

//2D array
//problem no 56
/*
Find the sum of all elements
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter row :");
// int row = sc.nextInt();
// System.out.println("Enter column :");
// int col = sc.nextInt();

// int[][] numbers = new int[row][col];
// //input
//     int sum=0;
// for(int i=0; i<row; i++){
//     for(int j=0; j<col; j++){
//         numbers[i][j]=sc.nextInt();
//         sum=numbers[i][j]+sum;
//       }
//     }
//      System.out.println("Sum of all elements : "+sum);
// sc.close();

// problem no 57
/*
Print the sum of each row
*/
//   Scanner sc = new Scanner(System.in);
//   System.out.println("Enter row :");
//   int row = sc.nextInt();
//   System.out.println("Enter column :");
//   int col = sc.nextInt();
//   int numbers[][] = new int[row][col];
   
//     //input
//     for(int i=0; i<row; i++){
//          int sum=0;
//         for(int j=0; j<col; j++) {
//             numbers[i][j] = sc.nextInt();
//             sum=numbers[i][j]+sum;
//         }
//           System.out.println("sum of  row "+(i+1)+" = "+sum);
//     }
  
//     sc.close();

    //problem no 58
    /*
    Add two matrices of the same size.
    */
//    Scanner sc= new Scanner(System.in);
//    System.out.println("Enter row :");
//    int row = sc.nextInt();
//    System.out.println("Enter column :");
//    int col = sc.nextInt();
   
//    int[][] a = new int [row][col];
   
//    int[][] b = new int [row][col];
   
//    int[][] result = new int [row][col];

//    System.out.println("Enter first matrix :");
//    for(int i=0; i<row; i++){
//     for(int j=0; j<col; j++){
//         a[i][j]= sc.nextInt();
//     }
//    }
//     System.out.println("Enter first matrix :");
//    for(int i=0; i<row; i++){
//     for(int j=0; j<col; j++){
//         b[i][j]= sc.nextInt();
//     }
//    } System.out.println("Enter first matrix :");
//    for(int i=0; i<row; i++){
//     for(int j=0; j<col; j++){
//         result[i][j]= a[i][j]+b[i][j];
//         System.out.print("result"+result[i][j]+" ");
//     }
//    }
//    System.out.println();
//    sc.close();

   //problem no 59
   /*
   Print the transpose (rows become columns)
   */
    //  Scanner sc= new Scanner(System.in);
    //  System.out.println("Enter row :");
    //  int row = sc.nextInt();
    //  System.out.println("Enter column :");
    //  int col = sc.nextInt();

    //  int numbers[][] = new int[row][col];
    //  //input
    //  for(int i=0; i<row; i++){
    //     for(int j=0; j<col; j++){
    //         numbers[i][j]=sc.nextInt();
    //     }
    //  }
    //  //output
    //  System.out.println("Transpose : ");
    //  for(int j=0; j<col; j++){
    //     for(int i=0; i<row; i++){
    //     System.out.print(numbers[i][j]+ " ");
    //     }
    //     System.out.println();
    //  }
     
    //  sc.close();

    //string
    //problem no 60
    /*
    Take an array of String input from the user & find the cumlutive (combined) length of all those string.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter size :");
//    int size = sc.nextInt();
//    String array[] = new String[size];
//    int TotalLength = 0;

//    for(int i=0; i<size; i++){
//     array[i]=sc.next();
//     TotalLength = TotalLength + array[i].length();
//    }
//    System.out.println(TotalLength);
//    sc.close();

//problem no 61
/*
input a string from the user.Create a new string called 'result' in which you will replace the letter 'e' in the original string with letter 'i'.
example
original = "eabcdef"   ;  result = "iabcdef"
original = "xyz"       ;  result = "xyz"
// */
// Scanner sc  = new Scanner(System.in);
// System.out.println("Enter str :");
// String str = sc.next();
// String result =" ";

// for(int i=0; i<str.length(); i++){
//     if(str.charAt(i)=='e'){
//         result = result+'i';
//     }
//     else{
//         result =result+str.charAt(i);
//     }
// }
// System.out.println("Final result = "+result);
// sc.close();

//problem no 62
/*
input an email from the user. you have to create a username from the email by deleting the part that comes after '@'. 
display that username to the user.
example 
email= "helloWorld123@gmail.com";
username = "helloWorld123"
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter email :");
// String email = sc.next();
// String username = " ";

// for(int i=0; i<email.length(); i++){
//     if(email.charAt(i)=='@'){
//         break;
//     }
//     else{
//         username = username + email.charAt(i);
//     }
// }
// System.out.println("username = "+ username);
// sc.close();

//problem no 63
/*
Count the vowels in a word
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter a word :");
// String word = sc.next();
// int count =0;

// for(int i=0; i<word.length(); i++){
//     char ch = word.charAt(i);
//     if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
//         count++;
//     }
//    }
//  System.out.println("Total vowels = "+ count);
//     sc.close();

//problem no 64
/*
Check if a word is a palindrome (like "madam")
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter a word :");   
// String word = sc.next();
// int start=0;
// int end =word.length()-1;
// int ans =0;
// while(start<end){
//     if(word.charAt(start)!=word.charAt(end)){
//         ans =1;
//         break;
//     }
//     start++;
//     end--;
// }
// if(ans==0){
//     System.out.println("The word is a palindrome.");
// }
// else{
//     System.out.println("The word is not a palindrome.");
// }
// sc.close();

//problem no 65
/*
Count the words in a sentence
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter a sentence :");   
// String sentence = sc.nextLine();
// String words[] = sentence.split(" ");
// System.out.println("Total words = "+ words.length);
// sc.close();
//string builder
 //problem no 66
    /*
    Take an array of String input from the user & find the cumlutive (combined) length of all those string.
    */
//    Scanner sc = new Scanner(System.in);
//    System.out.println("Enter size :");
//    int size = sc.nextInt();
//    String array[] = new String[size];
    
//    //input

//    for(int i=0; i<size; i++){
//     array[i]=sc.next();
//   }
//   StringBuilder sb = new StringBuilder();
//   int TotalLength = 0;
//   //output
//   for(int i=0; i<size; i++){
//     sb.append(array[i]);
//     TotalLength = TotalLength + array[i].length();
//   }
//     System.out.println("Combined string = "+ sb);
//     System.out.println("Total length = "+ TotalLength);
//    sc.close();

   //problem no 67
/*
input a string from the user.Create a new string called 'result' in which you will replace the letter 'e' in the original string with letter 'i'.
example
original = "eabcdef"   ;  result = "iabcdef"
original = "xyz"       ;  result = "xyz"
// */
// Scanner sc  = new Scanner(System.in);
// System.out.println("Enter str :");
// String str = sc.next();

// StringBuilder sb = new StringBuilder();

// for(int i=0; i<str.length(); i++){
//     if(str.charAt(i)=='e'){
//         sb.append('i');
//     }
//     else{
//         sb.append(str.charAt(i));
//     }
// }

// System.out.println("Final result  = "+ sb);
// sc.close();

//problem no 68
/*
input an email from the user. you have to create a username from the email by deleting the part that comes after '@'. 
display that username to the user.
example 
email= "helloWorld123@gmail.com";
username = "helloWorld123"
*/
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter email :");
// String email = sc.nextLine();
//  StringBuilder sb = new StringBuilder(email);


// for(int i=0; i<sb.length(); i++){
//     if(email.charAt(i)=='@'){
//         sb.delete(i,sb.length());
//         break;
//     }
    
// //     
// }
// System.out.println("username = "+sb);
// sc.close();

//problem no 69
/*
Reverse a word without using reverse()
*/
// Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a word :");
//         String word = sc.nextLine();
// StringBuilder sb = new StringBuilder(word);

//         for(int i=0; i<sb.length()/2; i++){
//             int front = i;
//             int back = sb.length()-1-i;   //5-1-0=4, 5-1-1=3, 5-1-2=2

//             char frontchar = sb.charAt(front);
//             char backchar = sb.charAt(back);

//             sb.setCharAt(front, backchar);
//             sb.setCharAt(back, frontchar);
//         }
//         System.out.println(sb);
//         sc.close();

//problem no 70
/*
Remove all spaces from a sentence
*/
// Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a sentence :");
//         String sentence = sc.nextLine();
//         StringBuilder sb = new StringBuilder(sentence);

//         for(int i=0; i<sb.length(); i++){
//             if(sb.charAt(i)==' '){
//                 sb.deleteCharAt(i);
//                 i--;  //decrease index to check the next character after deletion
//             }
//         }
//         System.out.println("Sentence without spaces : "+ sb);
//         sc.close();

//problem no 71
/*
Compress a word: "aaabb" becomes "a3b2"
*/
Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word :");
        String word = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<word.length(); i++){
            int count = 1;
            while(i<word.length()-1 && word.charAt(i)==word.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(word.charAt(i));
            if(count>1){
                sb.append(count);
            }
        }
        System.out.println("Compressed word : "+ sb);
        sc.close();
}
}

