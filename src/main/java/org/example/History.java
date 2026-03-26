package org.example;

public interface History {
    void save(String str);
    String undo();
}
