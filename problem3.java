public class problem3 {

    //function
    public static void PrintArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {

        
        //problem no 87
        /*
        Write a function printArray(int[] arr) to print any array. You'll use it everywhere.
        */
     int arr[]={7,2,9,4,1}; 
    //  PrintArray(arr);
     
     //problem no 89
     /*
     Sort {7, 2, 9, 4, 1} using bubble sort.
    //  */
    //     for(int i=0; i<arr.length-1; i++){
    //         for(int j=0; j<arr.length-i-1; j++){
    //             if(arr[j]>arr[j+1]){
    //                 //swap
    //                 int temp = arr[j];
    //                 arr[j]=arr[j+1];
    //                 arr[j+1]=temp;
    //             }
    //         }
    //     }
    //     PrintArray(arr);

        //problem no 90
        /*
        Change your bubble sort to sort in descending order (hint: flip one sign).
        */
    //    for(int i=0; i<arr.length-1; i++){
    //         for(int j=0; j<arr.length-i-1; j++){
    //             if(arr[j]<arr[j+1]){
    //                 //swap
    //                 int temp = arr[j];
    //                 arr[j]=arr[j+1];
    //                 arr[j+1]=temp;
    //             }
    //         }
    //     }
    //     PrintArray(arr);

        //problem no 91
        /*
        Sort the same array with s election sort and insertion sort.
        */
       //insertion sort
        // for(int i=1; i<arr.length; i++){
        //     int current =arr[i];
        //     int j= i-1;
        //     while(j>=0 && current<arr[j]){
        //         arr[j+1]=arr[j];
        //         j--;
        //     }
        //     arr[j+1]=current;
        // }
        // PrintArray(arr);

        //selection sort
        // for(int i=0; i<arr.length-1; i++){
        //     int smallest=i;
        //     for(int j=i+1; j<arr.length; j++){
        //         if(arr[smallest]>arr[j]){
        //             smallest = j;
        //         }
        //     }
        //     int temp = arr[smallest];
        //     arr[smallest]=arr[i];
        //     arr[i]=temp;
        // }
        // PrintArray(arr);

        //problem no 92
        /*
        On paper, write the array after each round of bubble sort for {4, 1, 3, 2}.

        Dry run
        int arr[] = {4,1,3,2}
        1>  4  1  3  2
        2>  1  3  2  4
        3>  1  2  3  4
        */
    
        //problem no 93
        /*
        Bonus: in bubble sort, if a full round makes no swaps, the array is already sorted. Add a boolean swapped check to stop early.
        */
       for(int i=0; i<arr.length-1; i++){
        boolean swapped =false;
        for(int j=0; j<arr.length-i-1; j++){
            if(arr[j]>arr[j+1]){
                int temp =arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;

                swapped =true;
            }
        }
        if(swapped==false){
            break;
        }
       }
       PrintArray(arr);
    }

}
