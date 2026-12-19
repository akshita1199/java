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
    Scanner sc = new Scanner(System.in);
    int price = sc.nextInt();
    System.out.println(" price = "+(price));
    int quantity =sc.nextInt();
    System.out.println(" quantity = "+(quantity));

    System.out.println("Total bill = "+(price*quantity));


    sc.close();
    }
}
