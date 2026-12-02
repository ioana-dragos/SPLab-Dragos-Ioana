package ro.uvt.models;

import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import ro.uvt.services.Visitor;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;


@Entity
@Table(name="museums")
public class Museum {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String city;

    @OneToMany(mappedBy = "museum", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Exhibition> exhibitions = new ArrayList<>();

    public Museum() {}

    public Museum(Long id,String name, String city)
    {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity()
    {
        return city;
    }

    public void setCity(String city){
        this.city = city;
    }

    public List<Exhibition> getExhibitions()
    {
        return exhibitions;
    }

    public void setExhibitions(List<Exhibition> exhibitions)
    {
        this.exhibitions=exhibitions;
    }

    public void addExibition(Exhibition exhibition)
    {
        exhibitions.add(exhibition);
        exhibition.setMuseum(this);
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}




