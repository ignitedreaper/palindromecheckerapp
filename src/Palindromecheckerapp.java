public class PalindromeCheckerApp {

    public static void main(String[] args) {

        // UC1
        System.out.println("=================================");
        System.out.println("   PALINDROME CHECKER APP");
        System.out.println("   Version: 1.0");
        System.out.println("=================================");

        // UC2: Hardcoded palindrome
        String word = "madam";
        String reversed = "";

        for(int i = word.length()-1; i>=0; i--)
        {
            reversed += word.charAt(i);
        }

        if(word.equals(reversed))
            System.out.println("UC2: " + word + " is Palindrome");
        else
            System.out.println("UC2: " + word + " is NOT Palindrome");

    }
}
