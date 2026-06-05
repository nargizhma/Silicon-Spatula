package model;

public enum Ingredient {

    BUN             (0.85),
    BEEF_PATTY      (1.80),
    CHICKEN_STRIP   (1.16),
    LETTUCE         (0.80),
    TOMATO          (0.90),
    CHEESE          (1.73),
    PICKLE          (0.46),
    LAVASH          (3.37),

    POTATO          (1.20),
    OIL             (1.08),

    KETCHUP         (0.43),
    MAYO            (0.43),
    BARBECUE        (0.65),

    HEAVY_CREAM     (1.50),
    DARK_CHOCOLATE  (1.60),
    BUTTER          (1.38),
    SUGAR           (0.30),

    COLA_SYRUP      (0.87),
    COFFEE_BEAN     (1.87),
    TEA_LEAF        (1.30),
    WATER           (0.87),
    MILK            (0.74),
    COLAZERO_SYRUP  (0.87),
    SPRITE_SYRUP    (0.87);

    private final double restockCost;

    Ingredient(double restockCost) {
        this.restockCost = restockCost;
    }

    //cost of ingredients per item
    public double getRestockCost() {
        return restockCost;
    }
}