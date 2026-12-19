
import java.util.Scanner;
public class input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        int sum= a+b;
        System.out.println(sum);

        //name
        String name =sc.next();
        System.out.println(name);
        sc.nextLine();
        String fullname = sc.nextLine();
        System.out.println(fullname);

        sc.close();
    }
}
