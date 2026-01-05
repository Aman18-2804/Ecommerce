public class StringDemo {
    public static void main(String[] args) {
        String s1 = new String("Aman");
        String s2 = "Aman";
        String s3 = "Aman";

        StringDemo s7 = new StringDemo();
        System.out.println(s7.toString().hashCode());

        StringDemo s8 = new StringDemo();
        System.out.println(s8.toString().hashCode());

        System.out.println(s7.equals(s8));

        System.out.println(s1.getClass());

        String s5 = new String("Ashwani");

        String s6 = "Raj";

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s1.hashCode());
        System.out.println(s5.hashCode());
        System.out.println(s6.hashCode());

        System.out.println(s2.equals(s3));

        System.out.println(s1);

        System.out.println(s2);
    }
}
