package org.ishika.BehaviouralDesignPattern;


//One object publishes an update, and all its registered observers receive the notification.
//The name Observer comes from the fact that some parts of the program (observers)
//are "watching" another part (subject) for changes. When something changes in the subject
//(for example, a new video is posted on YouTube), all the observers are notified.


import java.util.ArrayList;
import java.util.List;

interface Observer{
  void update(String name);
}

class Subscribers implements Observer{
  private String name;
  Subscribers(String name){
    this.name=name;
  }

  @Override
  public void update(String video){
    System.out.println(name + " got notification of " + video);
  }
}

interface Subject{
  void subscribe(Observer observer);
  void unsubscribe(Observer observer);
  void notifySubscribers(String videoName);
}

class YoutubeChannel implements Subject{

  List<Observer> list = new ArrayList<>();

  @Override
  public void subscribe(Observer observer) {
    list.add(observer);
  }

  @Override
  public void unsubscribe(Observer observer) {
    list.remove(observer);
  }

  @Override
  public void notifySubscribers(String videoName) {
    for(Observer observer: list){
      observer.update(videoName);
    }
  }

  public void uploadVideo(String videoName) {
    System.out.println("New video uploaded: " + videoName);
    notifySubscribers(videoName);
  }
}

public class ObserverDesignPattern {

  public static void main(String[] args) {
    YoutubeChannel channel = new YoutubeChannel();
    Subscribers s1 = new Subscribers("ishika");
    Subscribers s2 = new Subscribers("rohit");

    channel.subscribe(s1);
    channel.subscribe(s2);

    channel.uploadVideo("HarryPotter");

    channel.unsubscribe(s1);
    channel.uploadVideo("dsa");

  }
}
