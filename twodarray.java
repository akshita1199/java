import java.util.*;
public class twodarray {
    public static void main(String args[]){
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter row : ");
        // int rows = sc.nextInt();
        // System.out.println("Enter colum : ");
        // int cols = sc.nextInt();


        // int [][] numbers = new int[rows][cols];
        
        // //input
        // //row for loop
        // for(int i=0; i<rows; i++){
        //     //colum for loop
        //     for(int j=0; j<cols; j++){
        //         //  System.out.print("Enter element [" + i + "][" + j + "]: ");
        //         numbers[i][j] = sc.nextInt();
        //     }
        // }
        // //output

        // for(int i=0; i<rows; i++){
        //     for(int j=0; j<cols; j++){
        //         System.out.print(numbers[i][j] + " ");
        //     }
            
        // System.out.println();
        // }
        // sc.close();

        //que
        /*
        Take a matrix as input from the user.serch for a given number x and print the indices at which it occurs in the matrix.
        */
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter row : ");
       int rows = sc.nextInt();
       System.out.println("Enter colum : ");
       int cols = sc.nextInt();
        
       int [][] numbers = new int[rows][cols];
        
        //input
        //row for loop
        for(int i=0; i<rows; i++){
            //colum for loop
            for(int j=0; j<cols; j++){
                numbers[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Enter the number to search : ");
        int x = sc.nextInt();
        //output
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(numbers[i][j] == x){
                    System.out.println("Found at index : [" + i + "][" + j + "]");
                
                }
            }
        }

       sc.close();
    }
    
}
