public class DeluxPizza extends Pizza{
    public DeluxPizza(boolean veg) {
        super(veg);
        super.extraCheese();
        super.extraToppings();
    }

    @Override
    public void extraCheese() {}

    @Override
    public void extraToppings() {}
}
