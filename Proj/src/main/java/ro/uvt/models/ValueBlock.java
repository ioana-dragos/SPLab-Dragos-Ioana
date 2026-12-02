package ro.uvt.models;

import jakarta.persistence.*;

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
}
