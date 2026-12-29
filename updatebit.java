import java.util.*;
public class updatebit {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter operation (1 = set, o = clear):");   
    int operation = sc.nextInt();  
    int n =5;  //0101
    int pos = 1;

    int bitMask = 1<<pos;

    if(operation==1){
        //set
        int newNumber = bitMask | n;
        System.out.println(newNumber);
    }
    else{
        //clear
        int newbitMask = ~(bitMask);
        int newNumber = newbitMask & n;
        System.out.println(newNumber);
    }
    sc.close();
    
}
}
