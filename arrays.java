import java.util.Scanner;
public class arrays {

    public static void main(String args[]){
        // int []marks =new int[3];
        // int marks[]=new int[3];
        
        // marks[0]=97;
        // marks[1]=98;
        // marks[2]=95;
        // System.out.println(marks[0]);   //97 
        //  System.out.println(marks[1]);  //98
        //   System.out.println(marks[2]);  //95

        //loop
        // for(int i=0; i<3; i++){
        //     System.out.println(marks[i]);
    // }
        // second method
        // int marks[]={97,98,95};
        // for(int i=0; i<3; i++){
        //     System.out.println(marks[i]);
        // }

        // array  input 
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter size : ");
        // int size = sc.nextInt();
        // int numbers[] = new int[size]; //array size input

        // //input element
        // for(int i=0; i<size; i++){
        //     System.out.println("Enter element :");
        //     numbers[i]=sc.nextInt();
        // }

        // //output 
        // for(int i=0; i<size; i++){
        //     System.out.println(numbers[i]);
        // }
        // sc.close();

        // que 
        /*
        Take an array as input from the user. Search for a given number x and print the index at which it occurs.
         */
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter size : ");
         int size = sc.nextInt();   // array input
         int numbers[] = new int[size]; //array declared

        // //input element
        for(int i=0; i<size; i++){
        System.out.println("Enter element :");
             numbers[i]=sc.nextInt();
        }
        System.out.println("Enter x : ");
        int x = sc.nextInt();
        // //output 
         for(int i=0; i<numbers.length; i++){
            if(numbers[i]==x){
             System.out.println("x found at index :"+i);
         }
          }
           sc.close();

        }
}


