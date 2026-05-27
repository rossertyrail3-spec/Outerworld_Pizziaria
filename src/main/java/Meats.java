public class Meats implements Topping {

    private String name;
    private boolean extra;

    public Meats(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice(int size) {
        if (extra) {
            if (size == 8) return 0.50;

            else if (size == 12) return 1.00;

            else return 1.50;

        } else {

            if (size == 8) return 1.00;

            else if (size == 12) return 2.00;

            else return 3.00;

            }

        }

    @Override
    public boolean isExtra() {
        return false;
    }

    @Override
    public String toString() {
        return (extra ? "Extra " : "") + name;
    }
}



