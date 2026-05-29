public class Cheese implements Topping {
    private String name;
    private boolean extra;

    public Cheese(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    @Override
    public String getName() {
        return name ;
    }

    @Override
    public double getPrice(int size) {

        if (extra) {
            if (size == 8) return 0.30;

            else if (size == 12) return 0.60;

            else return 0.90;
        }else {
            if (size == 8) return 0.75;

            else if (size == 12) return 1.50;

            else return 2.25;

            }

        }

    @Override
    public boolean isExtra() {
        return extra;
    }

    @Override
    public String toString() {
        return (extra ? "Extra ": "") + name;
    }





}

