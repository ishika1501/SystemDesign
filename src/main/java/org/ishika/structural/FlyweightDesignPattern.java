package org.ishika.structural;

//The Flyweight Design Pattern is used when we need to create
//a large number of similar objects and want to save
//memory by sharing common data between them instead of storing duplicate data in every object.

import java.util.HashMap;
import java.util.Map;

interface TreeType {
  void draw(int x, int y);
}

class Tree implements TreeType {
  private String name;
  private String color;

  Tree(String name, String color) {
    this.name = name;
    this.color = color;
  }

  public void draw(int x, int y) {
    System.out.println(name + " tree of " + color + " color at (" + x + ", " + y + ")");
  }
}

class TreeFactory {
  private static Map<String, TreeType> trees = new HashMap<>();

  public static TreeType getTree(String name, String color) {
    String key = name + color;
    if (!trees.containsKey(key)) {
      trees.put(key, new Tree(name, color));
    }
    return trees.get(key);
  }
}

public class FlyweightDesignPattern {
  public static void main(String[] args) {
    TreeType tree1 = TreeFactory.getTree("Oak", "Green");
    TreeType tree2 = TreeFactory.getTree("Oak", "Green");
    TreeType tree3 = TreeFactory.getTree("Pine", "Dark Green");
    tree1.draw(10, 20);
    tree2.draw(30, 40);
    tree3.draw(50, 60);
    System.out.println(tree1 == tree2);
    System.out.println(tree1 == tree3);
  }
}
