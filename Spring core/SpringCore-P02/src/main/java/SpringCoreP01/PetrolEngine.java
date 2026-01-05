package SpringCoreP01;

public class PetrolEngine implements Engine{

    public  PetrolEngine()
    {
        System.out.println("PetrolEngine constructor...");
    }


    public int start() {
        return 1;
    }
}
