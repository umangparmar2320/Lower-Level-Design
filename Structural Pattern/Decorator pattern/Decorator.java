interface pizza{
    String getDescription();
    double getPrice();
}
class plainPizza implements pizza{
    @Override
    public String getDescription(){
        return "Plain Pizza";
    }
    public double getPrice(){
        return 100.00;
    }
}
class MargheritaPizza implements pizza {
    @Override
    public String getDescription() {
        return "Margherita Pizza";
    }
 
    @Override
    public double getPrice() {
        return 200.00;
    }
}

abstract class pizzaDecorator implements pizza{
    protected pizza p;

    public pizzaDecorator(pizza p){
        this.p =p;
    }
}
class ExtraCheese extends pizzaDecorator{
    public ExtraCheese(pizza p){
        super(p);
    }
    @Override
    public String getDescription() {
        return p.getDescription() + ", Extra Cheese";
    }
 
    @Override
    public double getPrice() {
        return p.getPrice() + 40.0;
    }
}
class Olives extends pizzaDecorator {
    public Olives(pizza p) {
        super(p);
    }
 
    @Override
    public String getDescription() {
        return p.getDescription() + ", Olives";
    }
 
    @Override
    public double getPrice() {
        return p.getPrice() + 30.0;
    }
}
class StuffedCrust extends pizzaDecorator {
    public StuffedCrust(pizza p) {
        super(p);
    }
 
    @Override
    public String getDescription() {
        return p.getDescription() + ", Stuffed Crust";
    }
 
    @Override
    public double getPrice() {
        return p.getPrice() + 50.0;
    }
}
public class Decorator {
    public static void main(String[] args) {
        // simple margarita pizza
        pizza myPizza = new MargheritaPizza();

        // Add Extra Cheese
        myPizza = new ExtraCheese(myPizza);

        // Add Olives
        myPizza = new Olives(myPizza);

        // Add Stuffed Crust
        myPizza = new StuffedCrust(myPizza);

        System.out.println("Pizza Description: " + myPizza.getDescription());
        System.out.println("Total Cost: ₹" + myPizza.getPrice());

        // pizza with margherita base with stuffed and cheese
        pizza myPizza2 = new Olives(new ExtraCheese(new MargheritaPizza()));
        
        System.out.println("Pizza Description: " + myPizza2.getDescription());
        System.out.println("Total Cost: ₹" + myPizza2.getPrice());

    }
}
