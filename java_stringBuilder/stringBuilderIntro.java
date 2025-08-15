package java_stringBuilder;

public class stringBuilderIntro{
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Tony");

        //output of created string
        System.out.println("The stringBuilder string: "+sb);

        //index of a string
        System.out.println("char at index 0: "+sb.charAt(0));

         //replace a string with particular string
        sb.setCharAt(2,'p');
        System.out.println("replacing a string: "+sb);

        //insert at particular positions stringName(index,string)
        System.out.println("insert a string at certain position: "+sb.insert(0,"s"));

        //delete at particular positions
        System.out.println("Delete at position: "+sb.delete(1,3));

        //reverse a string
        System.out.println("Reverse a string: "+sb.reverse());

        //using stringBuilder append
        System.out.println("using append: "+sb.append('k')); //name=name+'k'

        //the difference is in string it create string for every append in stack ..but in 
        //string builder the string modifications done in same string in same memory of stack
    }

}