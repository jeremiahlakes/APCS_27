/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
	scanner sc = new scanner(System.in);
      
   word = sc.nextLine();

   if (word.charAt(0) == 'a' || word.charAt(0) == 'e' || word.charAt(0) == 'i' || word.charAt(0) == 'o' || word.charAt(0) == 'u') {
      System.out.println(word + "way");
   }
   else {
      System.out.println(word.substring(1) + word.charAt(0) + "ay");
   }
      
	}
}
