package ro.uvt.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.*;
import ro.uvt.services.Visitor;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="exhibitions")
public class Exhibition {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private Long id;
    private String title;
    private String theme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="museum_id")
    @JsonIgnore
    private Museum museum;

    @OneToMany(mappedBy = "exhibition", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Room> rooms = new ArrayList<>();

    public Exhibition() { }

    public Exhibition(Long id, String title, String theme)
    {
        this.id= id;
        this.title=title;
        this.theme=theme;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public Museum getMuseum()
    {
        return museum;
    }

    public void setMuseum(Museum museum)
    {
        this.museum = museum;
    }

    public List<Room> getRooms()
    {
        return rooms;
    }

    public void setRooms(List<Room> rooms)
    {
        this.rooms=rooms;
    }

    public void addRoom(Room room)
    {
        rooms.add(room);
        room.setExhibition(this);
    }
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
