package service;
import model.Food;

public class ShoppingCart {
    private final Food[] items;

    public ShoppingCart(Food[] items){
        this.items = items.clone();
    }

    public double getTotal(){
        double total = 0.0;
        for(int i = 0; i < items.length; i++){
            total += items[i].getPrice() * items[i].getAmount();
        }
        return total;
    }

    public double getTotalWithDiscount() {
        double finalSum = 0.0;

        for(int i = 0; i < items.length; i++){
            double itemPrice = items[i].getPrice() * items[i].getAmount();
            double discountRate = items[i].getDiscount();
            double priceWithDiscount = itemPrice * (1 - discountRate / 100);
            finalSum += priceWithDiscount;
        }

        return finalSum;
    }

    public double getVegetarianTotal(){
        double finalSum = 0.0;

        for(int i = 0; i < items.length; i++){
            double itemPrice = items[i].getPrice() * items[i].getAmount();
            if (Boolean.TRUE.equals(items[i].getIsVegetarian())){
                finalSum += itemPrice;
            }
        }
        return finalSum;
    }
}
