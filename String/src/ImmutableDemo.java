public class ImmutableDemo {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = "Java";

        String s3 = s1.concat(" FullStack");

        String s4 = s2.concat("Full stack");

        System.out.println(s1 == s2);

        System.out.println(s3);
    }
}
