//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {// =====================
// UC7 Deque
// =====================
  String dqStr="refer";

  Deque<Character> deque=new LinkedList<>();

  for(char c:dqStr.toCharArray())
    deque.add(c);

  boolean dqPalindrome=true;

  while(deque.size()>1)
  {
    if(deque.removeFirst()!=deque.removeLast())
    {
      dqPalindrome=false;
      break;
    }
  }

  if(dqPalindrome)
    System.out.println("UC7: "+dqStr+" is Palindrome");
  else
    System.out.println("UC7: Not Palindrome");
}
