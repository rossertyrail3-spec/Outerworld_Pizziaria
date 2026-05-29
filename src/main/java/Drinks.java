public class Drinks {
    private String size;
    private String flavor;

    public Drinks(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
    public double getPrice() {
        if (size.equalsIgnoreCase("small")) return 2.00;
        else if (size.equalsIgnoreCase("medium")) return 2.50;
        else return 3.00;

    }

    @Override
    public String toString() {
        return String.format("%s %s - $%, 2f", size,flavor,getPrice());
    }

    public void add(Drinks drinks) {

    }
}

