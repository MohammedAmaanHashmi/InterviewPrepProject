package nap;

public class StringManipulation_Nab {
    public static void main(String[] args) {
        double number = 123.3456;
        // Converting the number to String??
        String input = String.valueOf(number);
        System.out.println(input);
        int index=input.indexOf(".");
    //    System.out.println(index);
        System.out.println(input.length()-index-1);
    }
}
