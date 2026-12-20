import java.util.*;
class BurgerMeal{
    //mandatory paramenters
    private final String bunType;
    private final String patty;
    
    //optional 
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String side;
    private final String drink;

    private BurgerMeal(BurgerBuilder builder){
        this.bunType = builder.bunType;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.side = builder.side;
        this.drink = builder.drink;
        
    }

    public String getBunType() {
        return bunType;
    }

    public String getPatty() {
        return patty;
    }

    public String getDrink() {
        return drink;
    }

    public static class BurgerBuilder{
        // Required
        private final String bunType;
        private final String patty;
 
        // Optional
        private boolean hasCheese;
        private List<String> toppings;
        private String side;
        private String drink;

        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }
        public BurgerBuilder withCheese(boolean b){
            this.hasCheese = b;
            return this;
        }
        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }
        public BurgerBuilder withSide(String side) {
            this.side = side;
            return this;
        }
        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }
        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }
    


}
public class BuilderPattern {
    // plain burger

    BurgerMeal plain = new BurgerMeal.BurgerBuilder("wheat","veg").build();

    // Burger with cheese only

    BurgerMeal cheeseBurger = new BurgerMeal.BurgerBuilder("mainda", "Non veg").withCheese(true).build();
    
    // Fully loaded burger
    List<String> toppings = Arrays.asList("lettuce", "onion", "jalapeno");
    BurgerMeal loadedBurger = new BurgerMeal.BurgerBuilder("multigrain", "chicken")
                                        .withCheese(true)
                                        .withToppings(toppings)
                                        .withSide("fries")
                                        .withDrink("coke")
                                        .build();
}
