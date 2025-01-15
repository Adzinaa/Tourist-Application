package org.example;

import java.io.BufferedWriter;
import java.io.IOException;

public interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String message, BufferedWriter writer) throws IOException;
}
