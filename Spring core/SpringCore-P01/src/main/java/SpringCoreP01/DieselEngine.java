package SpringCoreP01;

public class DieselEngine implements Engine{

    public DieselEngine()
    {
        System.out.println("DieselEngine constructor");
    }


    public int start() {
        return 1;
    }
}
