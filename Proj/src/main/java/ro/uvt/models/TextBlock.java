package ro.uvt.models;

import jakarta.persistence.*;
import ro.uvt.services.Visitor;

@Entity
@DiscriminatorValue("TEXT")
public class TextBlock extends ContentBlock{

    private String content;

    public TextBlock() {}

    public TextBlock(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
