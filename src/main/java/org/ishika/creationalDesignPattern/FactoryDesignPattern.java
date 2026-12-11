
package org.ishika.creationalDesignPattern;

interface Payment {
  void pay();
}

class CreditCard implements Payment {
  @Override
  public void pay() {
    System.out.println("Paid through CreditCard");
  }
}

class Upi implements Payment {
  @Override
  public void pay() {
    System.out.println("Paid through UPI");
  }
}

class ATMCard implements Payment {
  @Override
  public void pay() {
    System.out.println("Paid through ATMCard");
  }
}

class PaymentFactory {
  public Payment getPayment(String type) {
    if (type.equals("Upi")) {
      return new Upi();
    }
    else if (type.equals("ATMCard")) {
      return new ATMCard();
    }
    else if (type.equals("CreditCard")) {
      return new CreditCard();
    }
    else {
      throw new IllegalArgumentException("Invalid payment type");
    }
  }
}

public class FactoryDesignPattern {
  public static void main(String[] args) {
    PaymentFactory payment = new PaymentFactory();

    Payment pay1 = payment.getPayment("Upi");
    pay1.pay();

    Payment pay2 = payment.getPayment("CreditCard");
    pay2.pay();

    Payment pay3 = payment.getPayment("ATMCard");
    pay3.pay();
  }
}
