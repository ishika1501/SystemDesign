package org.ishika.BehaviouralDesignPattern;

//The Command Pattern is a Behavioural Design Pattern that converts a request or
// operation into an independent object.
//Instead of directly calling a method, we create an object that represents the action we want to perform.

interface Command {
  void execute();
}

class TV{
  public void turnOn() {
    System.out.println("TV is ON");
  }

  public void turnOff() {
    System.out.println("TV is OFF");
  }
}

class TurnOnCommand implements Command {
  private TV tv;
  TurnOnCommand(TV tv) {
    this.tv = tv;
  }
  @Override
  public void execute() {
    tv.turnOn();
  }
}


class TurnOffCommand implements  Command{
  private TV tv;
  TurnOffCommand(TV tv){
    this.tv=tv;
  }
  @Override
  public void execute() {
    tv.turnOff();
  }
}

class RemoteControl {
  private Command command;
  RemoteControl(Command command){
    this.command=command;
  }

  public void PressButton(){
    command.execute();
  }
}


public class CommandDesignPattern {
  public static void main(String[] args) {
    TV tv = new TV();
    Command command1= new TurnOnCommand(tv);
    RemoteControl control = new RemoteControl(command1);
    control.PressButton();
  }
}
