package org.ishika.structural;


//The Bridge Design Pattern is a structural design pattern
//that separates abstraction from implementation so that both can vary independently.

//The Bridge Design Pattern separates two things
//that can change independently so that we don't need to create too many classes.


interface Device{
  void turnOn();
  void turnOff();
}

class TV implements Device {
  public void turnOn() {
    System.out.println("TV is ON");
  }
  public void turnOff() {
    System.out.println("TV is OFF");
  }
}

class Radio implements Device {
  public void turnOn() {
    System.out.println("Radio is ON");
  }
  public void turnOff() {
    System.out.println("Radio is OFF");
  }
}


abstract  class RemoteControl{
  protected Device device;
  RemoteControl(Device device) {
    this.device = device;
  }
  abstract void turnOn();
  abstract void turnOff();
}


class BasicRemote extends RemoteControl {
  BasicRemote(Device device) {
    super(device);
  }
  @Override
  public void turnOn(){
    device.turnOn();
  }

  @Override
  public void turnOff(){
    device.turnOff();
  }
}


public class BridgeDesignPattern {

  public static void main(String[] args) {
    Device tv = new TV();
    RemoteControl remote1 = new BasicRemote(tv);

    remote1.turnOn();
    remote1.turnOff();



  }
}
