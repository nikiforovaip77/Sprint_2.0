package model;

public abstract class Food { //абстрактный класс
    protected int amount; // количество продукта в кг
    protected double price; // цена за единицу
    protected boolean isVegetarian; // вегетарианский ли продукт

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    // Геттеры для доступа к полям
    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return price;
    }
    public boolean isVegetarian() {
        return isVegetarian;
    }
}