package org.ishika.BehaviouralDesignPattern;

interface VendingState {
  void insertMoney();
  void selectProduct();
}

class NoMoneyState implements VendingState{

  @Override
  public void insertMoney() {
    System.out.println("Money inserted!");
  }

  @Override
  public void selectProduct() {
    System.out.println("first insert money to get product");
  }
}


class HasMoney implements VendingState{

  @Override
  public void insertMoney() {
    System.out.println("Money already inserted.");
  }

  @Override
  public void selectProduct() {
    System.out.println("Dispencing product.");
  }
}


class VendingMachine{

  private VendingState state;

  VendingMachine(){
    state = new NoMoneyState();
  }

  void setState(VendingState state) {
    this.state = state;
  }

  void insertMoney(){
    state.insertMoney();
    setState(new HasMoney());
  }
  void selectProduct() {
    state.selectProduct();
  }
}


public class StateDesignPattern {
  public static void main(String[] args) {
    VendingMachine machine = new VendingMachine();
    machine.selectProduct();
    machine.insertMoney();
    machine.insertMoney();
    machine.selectProduct();
  }
}
