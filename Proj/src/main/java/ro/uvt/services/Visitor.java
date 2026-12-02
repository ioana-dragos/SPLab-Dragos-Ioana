package ro.uvt.services;

import ro.uvt.models.ContentBlock;
import ro.uvt.models.Artwork;
import ro.uvt.models.Museum;
import ro.uvt.models.Room;
import ro.uvt.models.ValueBlock;
import ro.uvt.models.ImageBlock;
import ro.uvt.models.TextBlock;
import ro.uvt.models.Exhibition;
import ro.uvt.models.YearBlock;


public interface Visitor {
    void visit(Museum museum);
    void visit(Exhibition exhibition);
    void visit(Room room);
    void visit(Artwork artwork);
    void visit(TextBlock textBlock);
    void visit(ImageBlock imageBlock);
    void visit(ValueBlock valueBlock);
    void visit(YearBlock yearBlock);
}
