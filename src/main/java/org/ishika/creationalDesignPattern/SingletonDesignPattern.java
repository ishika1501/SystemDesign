package org.ishika.creationalDesignPattern;

class Database{
  private static Database db;
  private Database() {
    System.out.println("Database object created");
  }

  public static Database getInstance(){
    if(db == null){
      db = new Database();
    }
    return db;
  }
}

public class SingletonDesignPattern {
  public static void main(String[] args) {
    Database d1 = Database.getInstance();
    Database d2 = Database.getInstance();
    Database d3 = Database.getInstance();
    System.out.println(d1 == d2);
    System.out.println(d2 == d3);
  }
}


//1. Lazy Initialization – Creates object when needed
// (not thread-safe in your original implementation).

class Database3 {
  private static Database3 db;
  private Database3() {
    System.out.println("Database object created");
  }

  public static Database3 getInstance() {
    if (db == null) {
      db = new Database3();
    }
    return db;
  }
}

//This is called Eager Initialization. The instance is created when
// the class is initialized, and Java's class initialization guarantees thread safety.
//Java guarantees that class initialization is synchronized by the JVM.

class Database5 {
  private static final Database5 instance = new Database5();
  private Database5() {
    System.out.println("Database created");
  }
  public static Database5 getInstance() {
    return instance;
  }
}

