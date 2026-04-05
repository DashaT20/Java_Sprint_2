package model.constants;

public final class Discount {
    private Discount(){
        throw new AssertionError("Аттэншн! Создание обьекта этого класса не логично.");
    }

    public static final double RED_APPLE = 60.0;
    public static final double NONE = 0.0;
}
