import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        // Инициализация данных
        Meat meat = new Meat(5, 100.0); // 5 кг мяса по 100 руб/кг
        Apple redApples = new Apple(10, 50.0, Colour.RED); // 10 кг красных яблок по 50 руб/кг
        Apple greenApples = new Apple(8, 60.0, Colour.GREEN); // 8 кг зелёных яблок по 60 руб/кг

        // Создаём массив продуктов
        Food[] products = {meat, redApples, greenApples};

        // Инициализируем корзину
        ShoppingCart cart = new ShoppingCart(products);

        // Выводим результаты
        System.out.println("Общая сумма товаров без скидки: " + cart.getTotalPriceWithoutDiscount() + " руб.");
        System.out.println("Общая сумма товаров со скидкой: " + cart.getTotalPriceWithDiscount() + " руб.");
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + cart.getVegetarianTotalPrice() + " руб.");
    }
}
