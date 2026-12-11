package org.ishika.structural;

import java.util.ArrayList;
import java.util.List;

interface FileSystem {

  void showDetails();
}

class File implements FileSystem {

  String name;

  File(String name) {
    this.name = name;
  }

  @Override
  public void showDetails() {
    System.out.println("File: " + name);
  }
}

class Folder implements FileSystem {

  String name;
  List<FileSystem> files = new ArrayList<>();

  Folder(String name) {
    this.name = name;
  }

  void add(FileSystem item) {
    files.add(item);
  }

  @Override
  public void showDetails() {
    for (FileSystem file : files) {
      file.showDetails();
    }
  }
}

public class CompositeDesignPattern {

  public static void main(String[] args) {
    FileSystem f1= new File("Resume.pdf");
    FileSystem f2= new File("Notes.pdf");

    Folder folder = new Folder("personal doc");
    folder.add(f1);
    folder.add(f2);

    folder.showDetails();
  }
}
