public class GralicKnots {

    private double price = 1.50;

    public GralicKnots(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Garlic Knots - $%, .2f", price);
    }
}
