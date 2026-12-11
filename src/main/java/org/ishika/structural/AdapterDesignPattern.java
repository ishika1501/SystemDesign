package org.ishika.structural;


//Adapter Design Pattern
//An Adapter acts as a translator between two classes that cannot communicate directly.
//The Adapter Design Pattern is a structural design pattern that allows two incompatible interfaces to work together.

interface PaymentProcessor{
  void pay(double Amount);
}

class OldPayemnetGateWay{
  void makePayment(double amount){
    System.out.println("Payment of " + amount + " processed");
  }
}

class PaymentAdapter implements PaymentProcessor{
  OldPayemnetGateWay gateWay = new OldPayemnetGateWay();
  @Override
  public void pay(double amount){
    gateWay.makePayment(amount);
  }
}


public class AdapterDesignPattern {

  public static void main(String[] args) {
    PaymentProcessor paymentProcessor = new PaymentAdapter();
    paymentProcessor.pay(100);

  }
}
