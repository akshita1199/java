import java. util.HashSet;
public class recrsion2 {

    //que. 1
    // public static void TowerOfHanoi(int n, String src,String helper,String Dest){
    //     if(n==1){
    //         System.out.println("transfer disk  "+ n +"  from  "+ src +"  to  "+ Dest );  //only 1 disk baki hoy tyare tene dest par mokle
    //         return;
    //     }
    //     TowerOfHanoi(n-1, src, Dest, helper);  //disk ne helper par mokale
    //     System.out.println("transfer disk  "+n+"  from  "+src+"  to  "+Dest);   //moti disk ne dest par mokale
    //     TowerOfHanoi(n-1, helper, src, Dest);   // helper par raheli disk dest par mokale
    //      }

    //que 2
    // public static void PrintReverse(String str , int index){
    //     if(index==0){
    //         System.out.println(str.charAt(index));
    //         return;
    //     }
    //     System.out.print(str.charAt(index));
    //     PrintReverse(str, index-1);
    // }

    //que. 3
    // public static int first = -1;
    // public static int last = -1;

    // public static void FindOccurence(String str, int index, char element){
    //     if(index==str.length()){
    //         System.out.println(first);
    //         System.out.println(last);
    //         return;
    //     }
    //     char CurrentChar =str.charAt(index);
    //     if(CurrentChar==element){
    //         if(first== -1){
    //             first=index;
    //         }
    //         else{
    //             last=index;
    //         }

    //     }
    //     FindOccurence(str, index+1, element);
    // }

    //que. 4
//     public static boolean isSorted(int arr[], int index){
//         if(index ==arr.length-1){
//             return true;
//     }
//     // if(arr[index]<arr[index+1]){
//     //     //array is sorted till now
//     //     return isSorted(arr, index+1);
//     // }
//     // else{
//     //     return false;
//     // }
//     // method 2
//     if (arr[index]>=arr[index+1]){
//         return false;
//     }
//     else{
//         return true;
//     }
// }

//que. 5
// public static void MoveAllX(String str,int index,int count,String NewString){
//     if(index==str.length()){
//         for(int i=0; i<count; i++){
//             NewString +='x';
//         }
//         System.out.println(NewString);
//         return;
//     }
//     char CurrentChar = str.charAt(index);
//     if(CurrentChar=='x'){
//         count++;
//         MoveAllX(str, index+1, count, NewString);
//     }
//     else{
//         NewString += CurrentChar;
//         MoveAllX(str, index+1, count, NewString);
//     }
// }

// //que. 6
// public static boolean[] map = new boolean[26];
 
// public static void RemoveDuplicates(String str, int index,String NewString){
//     if(index==str.length()){
//         System.out.println(NewString);
//         return;
//     }
//     char CurrentChar =str.charAt(index);
//     if(map[CurrentChar - 'a']){
//         RemoveDuplicates(str, index+1, NewString);
//     }
//     else{
//         NewString+=CurrentChar;
//         map[CurrentChar - 'a']=true;
//         RemoveDuplicates(str, index+1, NewString);
//     }
// }

//que. 7
// public static void SubSequences(String str,int index, String NewString){
//     if(index==str.length()){
//         System.out.println(NewString);
//         return;
//     }
//     char CurrentChar =str.charAt(index);
//     //to be
//     SubSequences(str, index+1, NewString+CurrentChar);
//     //or not to be
//     SubSequences(str, index+1, NewString);
// }


//que. 8
// public static void uniqueSubSequences(String str,int index,String NewString,HashSet<String>set){
//     if(index == str.length()){
//         if(set.contains(NewString)){
//             return;
//         }
//         else{
//             System.out.println(NewString);
//             set.add(NewString);
//             return;
//         }
//     }
//     char CurrentChar = str.charAt(index);

//     //to be
//     uniqueSubSequences(str, index+1, NewString+CurrentChar, set);

//     //not to be
//     uniqueSubSequences(str, index+1, NewString, set);
// }

//que. 9
public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

public static void PrintKeypadCom(String str , int index , String  Combination){
    if(index==str.length()){
        System.out.println(Combination);
        return;
    }
    char CurrentChar = str.charAt(index);
    String mapping = keypad[CurrentChar-'0'];

    for(int i=0; i<mapping.length(); i++){
        PrintKeypadCom(str, index+1, Combination+mapping.charAt(i));
    }
}
        public static void main(String args[]){

        //que.1 Tower of Hanoi
        // int n = 3;
        // TowerOfHanoi(n, "S",  "H",  "D");   
        
        //que.2  print a string in reverse "abcd".
        // String str = "abcd";
        // PrintReverse(str,str.length()-1);

        //que. 3 find the 1st & last occurence of an element in string.
        // String str = "abaacdaefaah";
        // FindOccurence(str, 0, 'a');

        //que. 4 check if an array is Sorted (strictly increasing).
        // int arr[]={1,2,3,4,5};
        // System.out.println(isSorted(arr, 0));

        //que. 5 Move all 'x' to the end of thr string.
        // String str = "axbscxxd";
        // MoveAllX(str, 0, 0,  "");

        //que. 6 Remove duplicate in a String.
        // String str = "abbccda";
        // RemoveDuplicates(str, 0,  "");
   
        //que. 7  print all the subsequences of a string.
        // String str =  "abc";
        // SubSequences(str, 0 ,"");
    
        //que. 8 print all the unique subsequences of q string.
        // String str="aaa";
        // HashSet<String> set = new HashSet<>();
        // uniqueSubSequences(str,0, "",set);

        //que.9  print keypad Combination.
        String str ="23";
        PrintKeypadCom(str, 0, "");
    }




}
