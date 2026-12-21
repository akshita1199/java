import java.util.*;
public class loop {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // for loop

        // for(int i=0; i<3; i++){
        //     System.out.println("hello world");
        // }

        // //input levu
        // for(int i=0; i<3; i++){
        //     System.out.println("Enter number = ");
        //     int num = sc.nextInt();
        //      System.out.println(num);
        // }
        // print the numbers from 0 to 10.
        // for(int i=0; i<11; i++){
        //     System.out.print(i+" ");
        // }

        // while loop

        // int i=0;
        // while(i<11){
        //     System.out.print(i+" ");
        //     i++;
        // }

        // do while loop

        // int i=0;
        // do{
        //     System.out.print(i+" ");
        //     i++;
        // }while(i<11);

        //question 
        /*
        print the sum of first n Natural numbers.
        n=4
        */
    //    int sum = 0;
    //    int n =sc.nextInt();
    //    for(int i=0; i<=n; i++){
    //     sum = sum +  i;
       
    //    }
    //     System.out.println(sum);

    //question
    /*
    print the table of a number input by the user.
    n=2
    */
        int n = sc.nextInt();
        for(int i=1; i<=10; i++){
            System.out.println(n*i);
        }
        sc.close();
    }
    
}
