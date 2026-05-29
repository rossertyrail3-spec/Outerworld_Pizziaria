public class Sauce implements Topping {

    private String name;

    public Sauce(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getPrice(int size) {
        return 0.00;
    }

    public boolean isExtra() {
        return false;
    }


    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
