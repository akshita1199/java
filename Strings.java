
    import java.util.*;
public class Strings{
    public static void main(String args[]){
        //String declaration
        // String name = "Tony";
        // String fullname = "Tony Stark";
        // String sentence = "My name is Tony Stark";
        // System.out.println(name);
        // System.out.println(fullname);
        // System.out.println(sentence);

        //String input
        Scanner sc = new Scanner(System.in);
        //single word
        System.out.println("Enter name : ");
        String name = sc.next();
        sc.nextLine();
        System.out.println("name is : "+ name);
        //full line
        System.out.println("Enter fullname :");
        String fullname =sc.nextLine();
        System.out.println("Name is : "+fullname);
        sc.close();
    }
}
    

