import java.util.*;
public class concatenation {
public static void main(String[] args) {
    //concatenation
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter Firstname : ");
    String Firstname = sc.next();
    System.out.println("Enter Lastname : ");
    String Lastname = sc.next();

    String Fullname = Firstname +" "+Lastname;
    System.out.println("full name ="+ Fullname);
    sc.close();
}
    
}
