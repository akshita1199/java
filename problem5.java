public class problem5 {

    //problem no 103
    // public static boolean isSorted(int arr[] , int index ){
    //     if(index==arr.length-1){
    //         return true;
    //     }
    //     //check current element and next element
    //     if(arr[index]>arr[index+1]){
    //         return false;
    //     }
    //     //recursion call
    //     return isSorted(arr, index+1);
    // }

    //problem no 104
    // public static int first = -1;
    // public static int last  = -1;

    // public static void FindOccurences(int arr[], int index,int element ){
    //     if(index==arr.length){
    //         System.out.println(first);
    //         System.out.println(last);
    //         return;
    //     }
    //     if(arr[index]==element){
    //         if(first== -1){
    //             first = index;
    //         }
    //         else{
    //             last = index;
    //         }
    //     }
    //     FindOccurences(arr, index+1, element);
    // }

    //problem no 105

    // public static int CalculatePower(int x, int n){
        //method 1
    //     if(x==0){
    //         return 0;
    //     }
    //     if(n==0){
    //         return 1;
    //     }
    //     int xPowerm1 = CalculatePower(x, n-1);
    //     int xPower = x*xPowerm1;
    //     return xPower;

        //method 2
        
        // if(n==0){
        //     return 1;
        // }
        // if (x==0){
        //     return 0;
        // }
        // //fast power
        // int HalfPower =CalculatePower(x, n/2);
        // int HalfPowersq = HalfPower*HalfPower;
        // if(n%2!=0){
        //     HalfPowersq=HalfPowersq*x;
        // }
        // return HalfPowersq;

        // }

    //problem no 106

    // public static void PrintReverse(String str,int index){
    //     if(index==0){
    //         System.out.println(str.charAt(index));
    //         return;
    //     }
    //     System.out.println(str.charAt(index));
    //     PrintReverse(str,index-1);
    // }

    //problem no 107
    // public static void hanoiTower(int n,String src,String helper, String dest){
    //     if(n==1){
    //         System.out.println("move disk "+ n+" from  "+ src +" to "+dest);
    //         return;
    //     }
    //     hanoiTower(n-1, src, dest, helper);
    //     System.out.println("move disk  "+n + "  from  "+ src + " to "+ dest);
    //     hanoiTower(n-1, helper, src, dest);
    // }

    //problem no 108
    public static boolean IsPalindrome(String str,int start,int end){
        if(start>=end){
            return true;
        }
        if(str.charAt(start)!=str.charAt(end)){
            return false;
        }
        return IsPalindrome(str, start+1, end-1);
    }

    public static void main(String args[]){
    //problem no 103
    /*
    Check if {1, 2, 3, 4, 5} and {1, 3, 2} are sorted.
    */
//    int arr1[]={1,2,3,4,5};
//    int arr2[]={1,3,2};
//    System.out.println(isSorted(arr1, 0));
//    System.out.println(isSorted(arr2, 0));

    //problem no 104
    /*
    Find the first and last occurrence of 3 in {8, 3, 6, 9, 5, 3}.
//     */
//    int arr[]={8,3,6,9,5,3};
//    FindOccurences(arr,0,3);

    //problem no 105
    /*
    Calculate power(3, 5) using the fast method. Count how many calls it makes. 
    4 times recursion call
    */
//    int x=3,n=5;
//    int ans = CalculatePower(x, n);
// System.out.println(ans);

//problem no 106
/*
Print "java" in reverse using recursion.
*/
// String str ="java";
// PrintReverse(str, str.length()-1);

//problem no 107
/*
Run hanoi(3, "A", "B", "C") and follow the moves with 3 coins on paper.
*/
// int n=3;
// hanoiTower(n,"A","B","C");

//problem no 108
/*
Bonus: check if a string is a palindrome using recursion ("madam" gives true)
*/
String str ="MADAM";
System.out.println(IsPalindrome(str, 0,str.length()-1));
}
}
