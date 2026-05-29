import java.util.List;

public class Pizza {

    private int size;

    private String crust;

    private List<Topping> toppings;

    private Sauce sauce;

    private boolean stuffedCrust;

    public Pizza(int size, String crust, List<Topping> toppings, Sauce sauce, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
        this.sauce = sauce;
        this.stuffedCrust = stuffedCrust;
    }

    public Pizza(int size, String crust) {
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public Sauce getSauce() {
        return sauce;
    }

    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public double getBasePrice() {
        if (size == 8) return 8.50;
        else if (size == 12) return 12.00;
        else return 16.50;

    }

    public double getTotalPrice() {
        double total = getBasePrice();

        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(size +"\" Pizza\n");
        sb.append(" Crust: " + crust + "\n");
        sb.append(" Sauce: " +(sauce != null ? sauce.getName() : "none") + "\n");
        sb.append(" Stuffed Crust: " +(stuffedCrust ? "Yes" : "No") + "\n");
        sb.append(" Toppings:\n");

        for (Topping topping : toppings) {
            sb.append("  - " + topping.toString() + "\n");
        }
        sb.append(String.format("  Pizza Total: $%,.2f", getTotalPrice()));
        return sb.toString();
    }

    public void add(Pizza pizza) {
    }
}
