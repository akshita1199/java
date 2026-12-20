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

        Scanner sc = new Scanner(System.in);
        

        System.out.println("Enter first number : 'A'");
        double A = sc.nextDouble();

        System.out.println("enter second number : 'B'");
        double B = sc.nextDouble();

        System.out.println("Enter operator (+ , - , * , / :)");

        char op = sc.next().charAt(0);

        switch (op) {
            case '+' : System.out.println("Answer = "+(A+B));
            break;
            case '-' : System.out.println("Answer = "+(A-B));
            break;
            case '*' : System.out.println("Answer = "+(A*B));
            break;
            case '/' :
            if(B!=0){
                System.out.println("Answer = "+(A/B));
            }
            else{
                System.out.println("Cannot divide by zero");
            }        
            break;
            default : System.out.println("Invalid operator");
        }
        sc.close();
    }
}
