package org.ishika.BehaviouralDesignPattern;

//The Strategy Design Pattern is used when we have multiple ways of
// performing a task and want to switch between them without changing the main class.

interface DeliveryStrategy {

  int calculateFee();
}

class BikeDelivery implements DeliveryStrategy {

  @Override
  public int calculateFee() {
    return 50;
  }
}

class CycleDelivery implements DeliveryStrategy {

  @Override
  public int calculateFee() {
    return 30;
  }
}

class ExpressDelivery implements DeliveryStrategy {

  public int calculateFee() {
    return 60;
  }
}

class Order {
  private DeliveryStrategy strategy;
  Order(DeliveryStrategy strategy) {
    this.strategy = strategy;
  }
  public void calculateDeliveryFee() {
    System.out.println("Delivery fee: " + strategy.calculateFee());
  }
}

public class StrategyDesignPattern {
  public static void main(String[] args) {
    Order order = new Order(new BikeDelivery());
    order.calculateDeliveryFee();
  }
}
