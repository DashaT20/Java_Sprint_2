package model;
import static model.constants.Colour.RED;
import static model.constants.Discount.RED_APPLE;
import static model.constants.Discount.NONE;

public class Apple extends Food{
    private String colour;

    public Apple (int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount(){
        if (RED.equals(this.colour)){
            return RED_APPLE;
        }
        else {
            return NONE;
        }
    }
}
