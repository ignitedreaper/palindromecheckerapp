//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
// =====================
// UC9 Recursion
// =====================
  String rec="racecar";

  if(recursiveCheck(rec,0,rec.length()-1))
    System.out.println("UC9: "+rec+" is Palindrome");
  else
    System.out.println("UC9: Not Palindrome");

}
