package org.ishika.BehaviouralDesignPattern;


//The Template Method Pattern is a behavioural design pattern in which we define the skeleton (steps) of an
//algorithm in a parent class, but allow child classes to implement or customize certain steps.

abstract class Beverage{
  void prepareRecipe(){
    boilWater();
    addMainIngredient();
    pourInCup();
    addExtras();
  }
  void boilWater() {
    System.out.println("Boiling water...");
  }

  abstract void addMainIngredient();

  void pourInCup() {
    System.out.println("Pouring into cup...");
  }
  abstract void addExtras();
}


class Tea extends Beverage{
  @Override
  void addMainIngredient() {
    System.out.println("Adding tea leaves...");
  }

  @Override
  void addExtras() {
    System.out.println("Adding milk and sugar...");
  }
}

class Coffee extends Beverage {

  @Override
  void addMainIngredient() {
    System.out.println("Adding coffee powder...");
  }

  @Override
  void addExtras() {
    System.out.println("Adding milk and sugar...");
  }
}

public class TemplateDesignPattern {

  public static void main(String[] args) {
    Beverage tea = new Tea();
    System.out.println("Making Tea:");
    tea.prepareRecipe();

    System.out.println("\nMaking Coffee:");
    Beverage coffee = new Coffee();
    coffee.prepareRecipe();
  }
}
