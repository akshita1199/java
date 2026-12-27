
    import java.util.Scanner;
public class condition {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
         // //if else  adult or not adult
        // int age = sc.nextInt();
       
        // if(age>18){
        //     System.out.println("adult");
        // }
        // else{
        //     System.out.println("not adult");
        //}
        //even  and odd number
        // int x =sc.nextInt();
        // if(x%2==0){
        //     System.out.println("Even number");
        // }
        // else{
        //     System.out.println("odd number");
        // }

        // int a = sc.nextInt();
        // int b = sc.nextInt();

        // if(a==b){
        //     System.out.println("equal");
        // }
        // else{
        //     if(a>b){
        //     System.out.println("gratter");
        //     }
        //     else{
        //         System.out.println("lesser");
        //     }

        // }

        //else if condition

        //  if(a==b){
        //     System.out.println("equal");
        // }
        // else if(a>b){
        //     System.out.println("gratter");
        // }
        //  else{
        //     System.out.println("lesser");
        // }

        int button = sc.nextInt();

        // if(button==1){
        //     System.out.println("Hello");
        // }
        // else if(button==2){
        //     System.out.println("Namaste");
        // }
        // else if(button==3){
        //     System.out.println("Bonjour");
        // }
        // else{
        //     System.out.println("Invadil button");
        // }

        //switch 

        switch(button){
            case 1 : System.out.println("Hello");
            break;
            case 2 : System.out.println("namste");
            break;
            case 3 : System.out.println("bonjour");
            break;
            default : System.out.println("invalid button");
        }
        sc.close();
    }
    
}

