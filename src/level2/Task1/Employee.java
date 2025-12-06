package level2.Task1;

public class Employee {
    private int id;
    private String name;
    private String position;
    private String address;

    public Employee() {
    }

    public Employee(int id, String name, String position, String address) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "\n ID: " + id + "\n Name: " + name + "\n Position: " + position + "\n Address: " + address;
    }
}
