import java.util.*;

public class PalindromeCheckerApp {

    static boolean stackMethod(String text){

        Stack<Character> stack=new Stack<>();

        for(char c:text.toCharArray())
            stack.push(c);

        String reversed="";

        while(!stack.isEmpty())
            reversed+=stack.pop();

        return text.equals(reversed);
    }

    static boolean dequeMethod(String text){

        Deque<Character> deque=new ArrayDeque<>();

        for(char c:text.toCharArray())
            deque.addLast(c);

        while(deque.size()>1){

            if(deque.removeFirst()!=deque.removeLast())
                return false;
        }

        return true;
    }

    public static void main(String[] args){

        String text="madamimadam";

        System.out.println("UC13 Performance Comparison");

        long start1=System.nanoTime();
        boolean r1=stackMethod(text);
        long end1=System.nanoTime();

        long start2=System.nanoTime();
        boolean r2=dequeMethod(text);
        long end2=System.nanoTime();

        System.out.println("Stack Result: "+r1);
        System.out.println("Stack Time: "+(end1-start1)+" ns");

        System.out.println("Deque Result: "+r2);
        System.out.println("Deque Time: "+(end2-start2)+" ns");
    }
}

