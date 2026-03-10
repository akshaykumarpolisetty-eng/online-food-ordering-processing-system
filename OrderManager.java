package backend;

import java.util.*;

public class OrderManager {

FoodItem menu[]=new FoodItem[10];     // Array

HashMap<Integer,FoodItem> map=new HashMap<>();

Queue<Order> queue=new LinkedList<>();   // Queue

LinkedList<Order> history=new LinkedList<>(); // LinkedList

Stack<Order> cancelStack=new Stack<>();  // Stack

int orderId=1;

public void addFood(FoodItem f,int index){

menu[index]=f;

map.put(f.id,f);

}

public void placeOrder(int id){

FoodItem f=map.get(id);

Order o=new Order(orderId++,f);

queue.add(o);

System.out.println("Order placed: "+f.name);

}

public void processOrder(){

Order o=queue.poll();

history.add(o);

System.out.println("Processed: "+o.item.name);

}

public void cancelOrder(){

Order o=queue.poll();

cancelStack.push(o);

System.out.println("Cancelled: "+o.item.name);

}

}
