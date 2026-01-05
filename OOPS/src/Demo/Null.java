package Demo;

public class Null {

    public static void main(String[] args) {

        String s = null;

        try{

            int n = s.length();

            System.out.println(n);
        }

        catch(NullPointerException e)
        {
            e.printStackTrace();
        }

    }
}
