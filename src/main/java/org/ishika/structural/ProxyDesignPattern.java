package org.ishika.structural;


//The Proxy Design Pattern means creating a representative
//object (Proxy) that controls access to another object (Real Object).

//Imagine a user wants to check their bank balance.
//We don't want the user to directly access the actual bank account.
// First, we want to check whether the user is authenticated.
//So we create a Proxy that checks authentication before allowing access.


interface BankAccount {
  void checkBalance();
}

class RealBankAccount implements BankAccount {

  @Override
  public void checkBalance() {
    System.out.println("Your balance is Rs. 50,000");
  }
}

class ProxyBankAccount implements BankAccount{

  private RealBankAccount realAccount;
  private boolean isAuthenticated;

  ProxyBankAccount(Boolean isAuthenticated){
    this.isAuthenticated=isAuthenticated;
  }

  @Override
  public void checkBalance() {
    if (isAuthenticated){
      if (realAccount == null) {
        realAccount = new RealBankAccount();
      }
      realAccount.checkBalance();
    }else{
      System.out.println("Access Denied! Please login first.");
    }
  }
}


public class ProxyDesignPattern {
  public static void main(String[] args) {
    BankAccount account1 = new ProxyBankAccount(false);
    account1.checkBalance();
    System.out.println("----------------");
    BankAccount account2 = new ProxyBankAccount(true);
    account2.checkBalance();
  }
}
