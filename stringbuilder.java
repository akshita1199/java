public class stringbuilder {
    public static void main(String[] args) {
        //declaration
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        //char at index
        System.out.println(sb.charAt(0));

        //set char at index
        sb.setCharAt(0, 'P');
        System.out.println(sb);

        //insert char at index
        sb.insert(2, 'n');
        System.out.println(sb);

         //delete char at index
        sb.delete(2,3);
        System.out.println(sb);

             //append char at end
        sb.append("stark");
        System.out.println(sb.toString());

        //length of string
        System.out.println(sb.length());
    }
}
