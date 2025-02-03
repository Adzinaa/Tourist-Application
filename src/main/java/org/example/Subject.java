package org.example;

import java.io.BufferedWriter;
import java.io.IOException;

public interface Subject<T> {
    void registerObserver(Observer<T> observer);
    void removeObserver(Observer<T> observer);
    void notifyObservers(T message, BufferedWriter writer) throws IOException;
}
