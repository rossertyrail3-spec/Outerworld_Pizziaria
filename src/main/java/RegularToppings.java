public class RegularToppings implements Topping {

    private String name;
    private boolean extra;

    public RegularToppings(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice(int size) {
        return 0.00;
    }

    @Override
    public boolean isExtra() {
        return extra;
    }

    @Override
    public String toString() {
        return(extra ? "Extra " : "") + name;
    }
}
