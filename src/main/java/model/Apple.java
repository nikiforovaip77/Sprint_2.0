package model;

public class Apple extends Food implements Discountable {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true); // яблоки — вегетарианский продукт
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    @Override
    public double getDiscount() {
        return colour.equals("red") ? 60.0 : 0.0; // 60% скидка для красных яблок
    }
}
