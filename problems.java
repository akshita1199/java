import java.util.Scanner;

public class problems {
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
    }
}

