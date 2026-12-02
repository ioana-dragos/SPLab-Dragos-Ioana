package ro.uvt.services;

import ro.uvt.models.Museum;

public interface Observer {
    void update(Museum museum);
}
