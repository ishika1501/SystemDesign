package org.ishika.creationalDesignPattern;

interface Button{
  void render();
}

interface Checkbox{
  void render();
}

class WindowsButton implements Button{
  @Override
  public void render(){
    System.out.println("Windows Button");
  }
}

class WindowsCheckbox implements Checkbox {
  @Override
  public void render() {
    System.out.println("Windows Checkbox");
  }
}

class MacButton implements Button {
  @Override
  public void render() {
    System.out.println("Mac Button");
  }
}

class MacCheckbox implements Checkbox {
  @Override
  public void render() {
    System.out.println("Mac Checkbox");
  }
}

interface GUIFactory{
  Button createButton();
  Checkbox createCheckbox();
}

class WindowsGUI implements GUIFactory {
  @Override
  public Button createButton (){  // Error 1
    return new WindowsButton();
  }

  @Override
  public Checkbox createCheckbox() {
    return new WindowsCheckbox();   // Error 2
  }
}

class MacGUI implements GUIFactory {
  @Override
  public Button createButton() {
    return new MacButton();
  }

  @Override
  public Checkbox createCheckbox() {
    return new MacCheckbox();
  }
}


public class AbstractFactoryPattern {
  public static void main(String[] args) {
    GUIFactory factory = new MacGUI();

    // Factory creates the objects
    Button button = factory.createButton();
    Checkbox checkbox = factory.createCheckbox();

    button.render();
    checkbox.render();
  }
}
