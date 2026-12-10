/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
      String word = "I am a pig but I am a good pig cause I am a good pig doing good things"; 

      while(word.indexOf(" ") > -1) {
         word = word.substring(word.indexOf(" ") + 1);
         if (word.charAt(0) == 'a' || word.charAt(0) == 'e' || word.charAt(0) == 'i' || word.charAt(0) == 'o' || word.charAt(0) == 'u') {
            System.out.println(word + "way");
         }
         else {
            System.out.println(word.substring(1) + word.charAt(0) + "ay");
         }
      }
	}
}
