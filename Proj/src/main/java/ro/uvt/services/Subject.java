package ro.uvt.services;

import ro.uvt.models.Museum;

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers(Museum museum);
}
