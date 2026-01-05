public final class CustomImmutable {

    private final int id;
    private final String name;

    public CustomImmutable(int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString() {
        return "CustomImmutable{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
