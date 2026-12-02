package ro.uvt.models;

import jakarta.persistence.*;
import ro.uvt.services.Visitor;

@Entity
@DiscriminatorValue("VALUE")
public class ValueBlock extends ContentBlock{

    private Double estimatedValue;

    public ValueBlock() {}

    public ValueBlock(Double estimatedValue) {
        this.estimatedValue = estimatedValue;
    }

    public Double getEstimatedValue() {
        return estimatedValue;
    }

    public void setEstimatedValue(Double estimatedValue) {
        this.estimatedValue = estimatedValue;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
