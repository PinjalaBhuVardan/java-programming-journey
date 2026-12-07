public class ReverseStringExample {
    public static void main(String[] args) {
        String input = "Hello, World!";
        String reversed = reverseUsingStringBuilder(input);
        System.out.println("Reversed string: " + reversed);
    }

    public static String reverseUsingStringBuilder(String input) {
        if (input == null) {
            return null;
        }
        StringBuilder output = new StringBuilder(input).reverse();
        return output.toString();
    }
}
