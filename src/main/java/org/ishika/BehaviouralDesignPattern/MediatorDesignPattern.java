package org.ishika.BehaviouralDesignPattern;


//The Mediator Design Pattern is a Behavioural Design Pattern that reduces direct communication
// between multiple objects by introducing a central object called a Mediator.


import java.util.ArrayList;
import java.util.List;

interface ChatMediator{
  void sendMessage(String msg, User user);
  void addUser(User user);
}

class User{
  protected ChatMediator mediator;
  protected String name;

  User(ChatMediator mediator, String name) {
    this.mediator = mediator;
    this.name = name;
  }

  public void send(String message) {
    mediator.sendMessage(message, this);
  }

  public void receive(String message) {
    System.out.println(name + " received: " + message);
  }
}

class ChatRoom implements ChatMediator{
  private List<User> users = new ArrayList<>();
  @Override
  public void sendMessage(String msg, User user) {
    for(User user1:users){
      if(user1!=user){
        user1.receive(msg);
      }
    }
  }

  @Override
  public void addUser(User user) {
    users.add(user);
  }

}

public class MediatorDesignPattern {

  public static void main(String[] args) {
    ChatMediator chatRoom = new ChatRoom();
    User ishika = new User(chatRoom, "Ishika");
    User rahul = new User(chatRoom, "Rahul");
    User priya = new User(chatRoom, "Priya");

    chatRoom.addUser(ishika);
    chatRoom.addUser(rahul);
    chatRoom.addUser(priya);

    ishika.send("hello everyone");
  }
}
