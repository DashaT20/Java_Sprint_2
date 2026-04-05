import model.Food;
import model.Meat;
import model.Apple;
import service.ShoppingCart;

import static model.constants.Colour.GREEN;
import static model.constants.Colour.RED;

public class Main {

    public static void main(String[] args) {
        Food meat = new Meat(5, 100.0);
        Food redApple = new Apple(10, 50.0, RED);
        Food greenApple = new Apple(8, 60.0, GREEN);
        Food[] productsInCart = new Food[] {meat, redApple, greenApple};
        ShoppingCart myCart = new ShoppingCart(productsInCart);

        double totalWithoutDiscount = myCart.getTotal();
        double totalWithDiscount = myCart.getTotalWithDiscount();
        double vegetarianTotal = myCart.getVegetarianTotal();

        System.out.println("--- Отчет по корзине ---");
        System.out.printf("1. Общая сумма без скидки: %.2f руб.%n", totalWithoutDiscount);
        System.out.printf("2. Общая сумма со скидкой: %.2f руб.%n", totalWithDiscount);
        System.out.printf("3. Сумма вегетарианских продуктов: %.2f руб.%n", vegetarianTotal);
    }
}
