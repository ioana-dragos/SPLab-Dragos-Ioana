package ro.uvt.models;

import jakarta.persistence.*;
import ro.uvt.services.Visitor;

@Entity
@DiscriminatorValue("YEAR")
public class YearBlock extends ContentBlock{
    @Column(name = "creation_year")
    private int year;

    public YearBlock() {}

    public YearBlock(Integer year) {
        this.year = year;
    }

    public Integer getYear() {
        return year;
    }
    public void setYear(Integer year) {
        this.year = year;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
