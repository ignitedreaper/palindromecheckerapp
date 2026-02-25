//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  // =====================
// UC10 Ignore case & spaces
// =====================
  String input="A man a plan a canal Panama";

  String clean=input.replaceAll("\\s+","").toLowerCase();

  String cleanRev="";

  for(int k=clean.length()-1;k>=0;k--)
    cleanRev+=clean.charAt(k);

  if(clean.equals(cleanRev))
    System.out.println("UC10: Palindrome");
  else
    System.out.println("UC10: Not Palindrome");

}
