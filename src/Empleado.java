public class Empleado {

    private String name;
    private String lastName;
    private double earns;

    public Empleado (String name, String lastName, double earns) {
        this.name = name;
        this.lastName = lastName;

    }

    public Empleado () {
        this.name = name;
        this.lastName = lastName;

    }


    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getEarns() {
        return earns;
    }

    public void setEarns(double earns) {
        this.earns = earns;
    }
}
