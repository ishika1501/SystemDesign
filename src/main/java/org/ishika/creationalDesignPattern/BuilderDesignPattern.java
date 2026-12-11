package org.ishika.creationalDesignPattern;


//When do we use Builder Pattern?
//We generally use Builder Pattern when:
//1. An object has many fields or parameters.
//2. Some fields are mandatory, while others are optional.
//3. We want to avoid constructors with too many parameters.
//4. We want readable object creation.
//5. We want to create complex objects step by step.

class Car {

  private String engine;
  private int wheels;
  private int seats;
  private String color;
  private boolean sunroof;
  private boolean navigationSystem;

  private Car(CarBuilder builder) {
    this.engine = builder.engine;
    this.wheels = builder.wheels;
    this.seats = builder.seats;
    this.color = builder.color;
    this.sunroof = builder.sunroof;
    this.navigationSystem = builder.navigationSystem;
  }

  public void display() {
    System.out.println("Engine: " + engine);
    System.out.println("Wheels: " + wheels);
    System.out.println("Seats: " + seats);
    System.out.println("Color: " + color);
    System.out.println("Sunroof: " + sunroof);
    System.out.println("Navigation: " + navigationSystem);
  }

  static class CarBuilder {

    private String engine;
    private int wheels = 4;
    private int seats = 5;
    private String color = "Black";
    private boolean sunroof = false;
    private boolean navigationSystem = false;

    public CarBuilder setEngine(String engine) {
      this.engine = engine;
      return this;
    }

    public CarBuilder setWheels(int wheels) {
      this.wheels = wheels;
      return this;
    }

    public CarBuilder setSeats(int seats) {
      this.seats = seats;
      return this;
    }

    public CarBuilder setColor(String color) {
      this.color = color;
      return this;
    }

    public CarBuilder setSunroof(boolean sunroof) {
      this.sunroof = sunroof;
      return this;
    }

    public CarBuilder setNavigationSystem(boolean navigationSystem) {
      this.navigationSystem = navigationSystem;
      return this;
    }

    public Car build(){
      return new Car(this);
    }
  }
}


public class BuilderDesignPattern {
  public static void main(String[] args) {
    Car car = new Car.CarBuilder().setEngine("V8").setColor("yellow")
        .setSeats(5)
        .setSunroof(true)
        .build();

    car.display();
  }
}