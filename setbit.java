public class setbit {
    public static void main(String args[]){
        int n   =    5; //0101
        int pos = 1;
        int bitMask = 1<<pos;

        int NewNumber = bitMask | n;
        System.out.println(NewNumber);  // ans = 7(decimal value)
    }
}
