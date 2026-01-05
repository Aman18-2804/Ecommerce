public class Vowel {
    public static void main(String[] args) {
        String s1 = "Aman";

        int v=0,c=0;

        for (char ch : s1.toCharArray()) {
            char lower = Character.toLowerCase(ch);//this converts uppercase to lowercase
            if (Character.isLetter(lower)) //this ensures that only count letters
            {

                if ("aeiou".indexOf(lower) != -1) {
                    v++;
                } else {
                    c++;
                }
            }

        }

        System.out.println("vowel count :"+v);
        System.out.println("Consonant count :"+c);

    }
}
