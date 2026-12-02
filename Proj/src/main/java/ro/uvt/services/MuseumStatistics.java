package ro.uvt.services;

import ro.uvt.models.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

import java.util.Map;

public class MuseumStatistics implements Visitor {

    private int totalArtworks = 0;
    private double totalInsuredValue = 0.0;
    private Map<String, Integer> artworksPerRoom = new LinkedHashMap<>();

    @Override
    public void visit(Museum museum) {
        List<Exhibition> exhibitions = museum.getExhibitions();
        for (int i = 0; i < exhibitions.size(); i++) {
            exhibitions.get(i).accept(this);
        }
    }

    @Override
    public void visit(Exhibition exhibition) {
        List<Room> rooms = exhibition.getRooms();
        for (int i = 0; i < rooms.size(); i++) {
            rooms.get(i).accept(this);
        }
    }

    @Override
    public void visit(Room room) {
        List<Artwork> artworks = room.getArtworks();
        artworksPerRoom.put(room.getName(), artworks.size());
        for (int i = 0; i < artworks.size(); i++) {
            artworks.get(i).accept(this);
        }
    }

    @Override
    public void visit(Artwork artwork) {
        totalArtworks++;
        List<ContentBlock> blocks = artwork.getContentBlocks();
        for (int i = 0; i < blocks.size(); i++) {
            blocks.get(i).accept(this);
        }
    }

    @Override
    public void visit(TextBlock textBlock) { }

    @Override
    public void visit(ImageBlock imageBlock) { }

    @Override
    public void visit(ValueBlock valueBlock) {
        if (valueBlock.getEstimatedValue() != null) {
            totalInsuredValue += valueBlock.getEstimatedValue();
        }
    }

    @Override
    public void visit(YearBlock yearBlock) { }

    public int getTotalArtworks() {
        return totalArtworks;
    }

    public double getTotalInsuredValue() {
        return totalInsuredValue;
    }

    public Map<String, Integer> getArtworksPerRoom() {
        return artworksPerRoom;
    }
}
