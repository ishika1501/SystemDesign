package org.ishika.BehaviouralDesignPattern;

//The Iterator Design Pattern is used to access elements of a collection one
//by one without exposing the internal structure of that collection.

interface SongIterator {
  boolean hasNext();
  String next();
}


//1. Stores all the songs.
//2. Provides an iterator to traverse those songs.

class PlayList {
  private String[] songs;
  PlayList(String[] songs) {
    this.songs = songs;
  }

  public SongIterator getIterator() {
    return new PlaylistIterator(songs);
  }
}

class PlaylistIterator implements SongIterator {

  private String[] songs;
  private int index = 0;

  public PlaylistIterator(String[] songs) {
    this.songs = songs;
  }

  @Override
  public boolean hasNext() {
    return index < songs.length;
  }

  @Override
  public String next() {
    if (hasNext()) {
      return songs[index++];
    }
    return null;
  }
}

public class IteratorDesignPattern {
  public static void main(String[] args) {
    String[] songs = {"Perfect", "Shape of You", "Believer"};
    PlayList playlist = new PlayList(songs);
    SongIterator iterator = playlist.getIterator();
    while (iterator.hasNext()) {
      System.out.println(iterator.next());
    }
  }
}
