package backend;

public class MainServer {

public static void main(String[] args){

OrderManager m=new OrderManager();

m.addFood(new FoodItem(1,"Pizza",250),0);
m.addFood(new FoodItem(2,"Burger",150),1);
m.addFood(new FoodItem(3,"Biryani",300),2);

m.placeOrder(1);

m.placeOrder(2);

m.processOrder();

}

}