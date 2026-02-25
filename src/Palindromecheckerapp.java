import java.util.*;

interface PalindromeStrategy {

    boolean check(String text);

}

class StackStrategy implements PalindromeStrategy {

    public boolean check(String text) {

        Stack<Character> stack = new Stack<>();

        for(char c : text.toCharArray())
            stack.push(c);

        String reversed="";

        while(!stack.isEmpty())
            reversed += stack.pop();

        return text.equals(reversed);
    }
}

class DequeStrategy implements PalindromeStrategy {

    public boolean check(String text) {

        Deque<Character> deque = new ArrayDeque<>();

        for(char c : text.toCharArray())
            deque.addLast(c);

        while(deque.size()>1){

            if(deque.removeFirst()!=deque.removeLast())
                return false;
        }

        return true;
    }
}

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("UC12 Strategy Pattern");

        System.out.print("Enter text: ");
        String input = sc.nextLine();

        System.out.println("1 Stack Strategy");
        System.out.println("2 Deque Strategy");

        int choice = sc.nextInt();

        PalindromeStrategy strategy;

        if(choice==1)
            strategy=new StackStrategy();
        else
            strategy=new DequeStrategy();

        if(strategy.check(input))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}
