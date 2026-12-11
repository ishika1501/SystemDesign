package org.ishika.structural;

interface Coffee{
  int cost();
}

class SimpleCoffee implements Coffee {
  public int cost() {
    return 100;
  }
}


class CoffeeDecorator implements Coffee {
  Coffee coffee;
  CoffeeDecorator(Coffee coffee){
    this.coffee= coffee;
  }
  public int cost() {
    return coffee.cost();
  }
}

class MilkDecorator extends CoffeeDecorator {
  MilkDecorator(Coffee coffee){
    super(coffee);
  }
  @Override
  public int cost(){
    return coffee.cost() + 200;
  }
}

class ChocolateDecorator extends CoffeeDecorator{
  ChocolateDecorator(Coffee coffee){
    super(coffee);
  }
  @Override
  public int cost(){
    return coffee.cost()+150;
  }
}

public class DecoratorDesignPattern {
  public static void main(String[] args) {
    Coffee coffee = new SimpleCoffee();
    coffee = new MilkDecorator(coffee);
    coffee = new ChocolateDecorator(coffee);
    System.out.println("Total cost: " + coffee.cost());
  }
}
