public class PalindromeCheckerApp {

    public static void main(String[] args) {

        // UC1
        System.out.println("PALINDROME CHECKER APP");

        // UC2
        String word="madam";
        String reversed="";
        for(int i=word.length()-1;i>=0;i--)
            reversed+=word.charAt(i);

        if(word.equals(reversed))
            System.out.println("UC2: Palindrome");

        // UC3
        String text="level";
        String rev="";
        for(int i=text.length()-1;i>=0;i--)
            rev+=text.charAt(i);

        if(text.equals(rev))
            System.out.println("UC3: Palindrome");

        // UC4 char array
        String str="radar";
        char arr[]=str.toCharArray();

        int start=0;
        int end=arr.length-1;
        boolean palindrome=true;

        while(start<end)
        {
            if(arr[start]!=arr[end])
            {
                palindrome=false;
                break;
            }
            start++;
            end--;
        }

        if(palindrome)
            System.out.println("UC4: "+str+" is Palindrome");
        else
            System.out.println("UC4: Not Palindrome");

    }
}
}
