public class Pizza {

    private int price;
    private boolean veg;
    private int exCheesePrice = 100;
    private int exToppingsPrice = 150;
    private int backPackPrice  = 20;

    private int basePizzaPrice;

    private boolean isExtraCheeseAdded;
    private boolean isExtraToppingAdded;
    private boolean isOptedForTakeAway;

    public Pizza(boolean veg) {
        this.veg = veg;
        if(this.veg){
            this.price  = 300;
        }
        else{
            this.price = 400;
        }
        basePizzaPrice = this.price;
    }

    public void extraCheese(){
        isExtraCheeseAdded = true;
        this.price += exCheesePrice;
    }

    public void extraToppings(){
        isExtraToppingAdded = true;
        this.price += exToppingsPrice;
    }

    public void takeAway(){
        isOptedForTakeAway = true;
        this.price += backPackPrice;
    }

    public void getBill(){
        String bill = "";
        System.out.println("Pizza "+basePizzaPrice);
        if(isExtraCheeseAdded){
            bill += "Extra cheese added: "+exCheesePrice+"\n";
        }
        if(isExtraToppingAdded){
            bill += "Extra toppings added: "+exToppingsPrice+"\n";
        }
        if(isOptedForTakeAway){
            bill += "Take away: "+backPackPrice+"\n";
        }
        bill += "Bill: "+this.price+"\n";
        System.out.println(bill);
    }

}