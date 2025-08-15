package java_strings;

public class stringParse {
    public static void main(String[] args) {
        String name="123";
        int number=Integer.parseInt(name);
        System.out.println("the string to number is: "+number);

        int digit=456;
        String output=Integer.toString(digit);
        System.out.println("the digit to string is: "+output);
    }
    
}
