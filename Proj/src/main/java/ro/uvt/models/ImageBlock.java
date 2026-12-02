package ro.uvt.models;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("IMAGE")
public class ImageBlock extends ContentBlock{
    private String imageUrl;

    public ImageBlock() {}

    public ImageBlock(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
