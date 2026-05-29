import java.util.List;

public class Order {

    private List<Pizza> pizzas;

    private List<Drinks> drinks;

    private List<GralicKnots> gralicKnots;

    public Order(List<Pizza> pizzas, List<Drinks> drinks, List<GralicKnots> gralicKnots) {
        this.pizzas = pizzas;
        this.drinks = drinks;
        this.gralicKnots = gralicKnots;
    }

    public Order() {

    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public List<Drinks> getDrinks() {
        return drinks;
    }

    public List<GralicKnots> getGralicKnots() {
        return gralicKnots;
    }

    public void addPizza(Pizza pizza) {
        addPizza(pizza);
    }
    public void addDrink(Drinks drinks) {
        addDrink(drinks);
    }
    public void addGarlicKnots(GarlicKnots knots) {
        addGarlicKnots(knots);
    }
    public boolean isValid() {
        return !pizzas.isEmpty() || !drinks.isEmpty() || !gralicKnots.isEmpty();
    }
    public double getTotalPrice() {
        double total = 0;

        for (Pizza pizza : pizzas) {
            total += pizza.getTotalPrice();
        }
        for (Drinks drink : drinks) {
            total += drink.getPrice();
        }
        for (GralicKnots knots : gralicKnots) {
            total += knots.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("==========================\n");
        sb.append("    YOUR ORDER SUMMARY\n");
        sb.append("==========================\n");

        if (!pizzas.isEmpty()) {
            sb.append("PIZZAS:\n");
            for (int i = 0; i < pizzas.size(); i++) {
                sb.append("Pizza #" + (i + 1) + ":\n");
                sb.append(pizzas.get(i).toString() + "\n");
            }
        }

        if (!drinks.isEmpty()) {
            sb.append("DRINKS:\n");
            for (Drinks drink : drinks) {
                sb.append(" - " + drink.toString() + "\n");
            }
        }

        if (!gralicKnots.isEmpty()) {
            sb.append("GRALIC KNOTS:\n");
            for (GralicKnots knots : gralicKnots) {
                sb.append(" - " + knots.toString() + "\n");
            }
        }

        sb.append("========================================\n");
        sb.append(String.format("ORDER TOTAL: $%,.2f%n", getTotalPrice()));
        sb.append("========================================\n");
        return sb.toString();
    }
}
