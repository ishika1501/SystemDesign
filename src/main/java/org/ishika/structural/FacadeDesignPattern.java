package org.ishika.structural;

//The Facade Design Pattern is a structural design pattern that provides a simplified interface to a complex system.


class TVV {
  void turnOn() {
    System.out.println("TV is ON");
  }
}

class SoundSystem {
  void turnOn() {
    System.out.println("Sound System is ON");
  }
}

class DVDPlayer {
  void playMovie() {
    System.out.println("Movie is playing");
  }
}

class HomeTheater{
  TVV tv = new TVV();
  SoundSystem sound = new SoundSystem();
  DVDPlayer dvd = new DVDPlayer();

  void watchMovie() {
    tv.turnOn();
    sound.turnOn();
    dvd.playMovie();
  }
}

public class FacadeDesignPattern {
  public static void main(String[] args) {
    HomeTheater homeTheater = new HomeTheater();
    homeTheater.watchMovie();
  }
}
