import java.util.*;

public class pattern {
    public static void main(String args[]){
        //solid rectangle
        // *****
        // *****  n=4  m=5
        // *****
        // *****
        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();
        // System.out.println("Enter m :");
        // int m = sc.nextInt();
        
        // //outer loop row
        // for(int i=1; i<=n; i++){
        //  //inner loop colum 
        //     for(int j=1; j<=m; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // sc.close();

        //hollow ractangle  n=4 m=5
        //*****
        //*   *
        //*   *
        //***** 

        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();
        // System.out.println("Enter m :");
        // int m = sc.nextInt();

        // // outer
        // for(int i=1; i<=n; i++){
        //     //inner
        //     for(int j=1; j<=m; j++){
        //         //cell  (i , j) 
        //         if(i==1 || j==1 || i==n || j==m){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
        
        // sc.close();
        
        //half pyramid  n=4
        //* 
        //**
        //***   n=4
        //****

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();

        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        // sc.close();

        //inverted half pyramid  n=4
        //****
        //***
        //**
        //* 

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();

        // for(int i=n; i>=1; i--){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        //     sc.close();

        // }

        //inverted half paramid ( rotated by 180 deg)  n=4
        //   *  3 space + 1 * = 4
        //  **  2 space + 2 * = 4  4 =row
        // ***  1 space + 3 * = 4
        //****  0 space + 4 * = 4
        //  Scanner sc = new Scanner(System.in);
        //  System.out.println("Enter n :");
        //  int n = sc.nextInt();
        //  //outer
        //  for(int i=1; i<=n; i++){
        //     //inner
        //     //space print  n-i
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     //inner loop
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();

        //  }
        //  sc.close();

        //hale pyramid with Number   n=5
        //1
        //12
        //123
        //1234
        //12345
        //   Scanner sc = new Scanner(System.in);
        //   System.out.println("Enter n :");
        //   int n = sc.nextInt();
        // //  //outer
        //   for(int i=1; i<=n; i++){
        //    // inner
        //    for(int j=1; j<=i; j++){
        //     System.out.print(j+" ");
        //    }
        //    System.out.println();
        //   }
        //   sc.close();

        //inverted half pyramid with number  n=5
        //12345
        //1234
        //123
        //12
        //1

        //  Scanner sc = new Scanner(System.in);
        //   System.out.println("Enter n :");
        //    int n = sc.nextInt();
        //  //  //outer
        //    for(int i=1; i<=n; i++){
        // //inner
        //     for(int j=1; j<=n-i+1; j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        //    }
        //    sc.close();

           // floyd's tringle  n=5
           //1
           //2 3
           //4 5 6
           //7 8 9 10
           //11 12 13 14 15

        //  Scanner sc = new Scanner(System.in);
        //   System.out.println("Enter n :");
        //    int n = sc.nextInt();
        //    int number=1;
        //  //  //outer
        //    for(int i=1; i<=n; i++){
        // //inner
        //     for(int j=1; j<=i; j++){
        //         System.out.print(number+" ");
        //         number++;
        //     }
        //     System.out.println();
        //    }
        //    sc.close();

        // 0-1 triangle  n=5
        // 1
        // 0 1
        // 1 0 1
        // 0 1 0 1
        // 1 0 1 0 1

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();

        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         int sum= i+j;
        //         if(sum%2==0){
        //             System.out.print("1"+" ");
        //         }
        //         else{
        //             System.out.print("0"+" ");
        //         }
        //     }
        //     System.out.println();
        // }
        // sc.close();
     
        //butterfly pattern  n=4
        // *      *
        // **    **
        // ***  ***
        // ********
        // ********
        // ***  ***
        // **    **
        // *      *

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();

        // //first part
        // for(int i=1; i<=n; i++){
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //         // space print
        //         int space= 2*(n-i);
        //         for(int j=1; j<=space; j++){
        //             System.out.print(" ");
        //         }
        //         // * print
        //         for(int j=1; j<=i; j++){
        //             System.out.print("*");
        //         }
        //         System.out.println();
        // }
        // //second part
        // for(int i=n; i>=1; i--){
        //     // * print
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //         // space print
        //         int space= 2*(n-i);
        //         for(int j=1; j<=space; j++){
        //             System.out.print(" ");
        //         }
        //         // * print
        //         for(int j=1; j<=i; j++){
        //             System.out.print("*");
        //         }
        //         System.out.println();
        // }
        // sc.close();

        //solid Rhombus  n= 5
        //    *****
        //   *****
        //  *****
        // *****
        //***** 

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();
        
        // for(int i=1; i<=n; i++){
        //     // space print
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //      // * print
        //      for(int j=1; j<=n; j++){
        //         System.out.print("*");
        //      }
        //     System.out.println();
        // }
        // sc.close(); 

        //Number pyramid  n=5
        //    1
        //   2 2
        //  3 3 3
        // 4 4 4 4
        //5 5 5 5 5

        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter n :");
        // int n = sc. nextInt();

        // for(int i=1; i<=n; i++){
        //     // space
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     // num(i) + space print
        //     for(int j=1; j<=i; j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }
        // sc.close();

        //palindromic pattern  n=5
        //    1
        //   212
        //  32121
        // 4321234
        //543212345

        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter n :");
        // int n = sc.nextInt();
        
        // for(int i=1; i<=n; i++){
        //     //space
        //     for(int j=1; j<=n-i; j++){
        //         System.out.print(" ");
        //     }
        //     // first half number
        //     for(int j=i; j>=1; j--){
        //         System.out.print(j);
        //     }
        //     //second half number
        //     for(int j=2; j<=i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }
        
        // sc.close();

        // diamond pattern n=4
        //    *
        //   ***
        //  *****
        // ******* 
        //  *****
        //   ***
        //    *

        Scanner sc = new Scanner (System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();
        // first part
        for(int i=1; i<=n; i++){
            //space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // * print
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //second part
        for(int i=n; i>=1; i--){
            //space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // * print
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
