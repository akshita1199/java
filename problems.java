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

    */
   
    //problem no 6
    /*
    Ask the user to enter the number of the month & print the name of the month. for eg. For '1' print 'January', '2' print 
    'February' & so on.
    */
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter month number (1 to 12):");
    int month = sc. nextInt();
    
    switch (month){
        case 1 : System.out.println("January");
        break;
        case 2 : System.out.println("February");
        break;
        case 3 : System.out.println("March");
        break;
        case 4 : System.out.println("April");
        break;
        case 5 : System.out.println("May");
        break;
        case 6 : System.out.println("June");
        break;
        case 7 : System.out.println("July");
        break;
        case 8 : System.out.println("August");
        break;
        case 9 : System.out.println("September");
        break;
        case 10 : System.out.println("October");
        break;
        case 11 : System.out.println("November");
        break;
        case 12 : System.out.println("December");
        break;
        default : System.out.println("Invalid month number");
    }
    sc.close();
    }
}
