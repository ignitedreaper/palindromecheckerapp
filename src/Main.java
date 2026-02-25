//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {// =====================
// UC8 Linked List
// =====================
  String llStr="madam";

  LinkedList<Character> list=new LinkedList<>();

  for(char c:llStr.toCharArray())
    list.add(c);

  boolean llPalindrome=true;

  int i=0;
  int j=list.size()-1;

  while(i<j)
  {
    if(list.get(i)!=list.get(j))
    {
      llPalindrome=false;
      break;
    }
    i++;
    j--;
  }

  if(llPalindrome)
    System.out.println("UC8: "+llStr+" is Palindrome");
  else
    System.out.println("UC8: Not Palindrome");

}
