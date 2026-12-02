package ro.uvt.services;

import org.springframework.stereotype.Service;
import ro.uvt.models.*;
import ro.uvt.persistence.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MuseumsService {

    private final MuseumRepository museumRepository;
    private final ExhibitionRepository exhibitionRepository;
    private final RoomRepository roomRepository;
    private final ArtworkRepository artworkRepository;

    public MuseumsService(MuseumRepository museumRepository,
                          ExhibitionRepository exhibitionRepository,
                          RoomRepository roomRepository,
                          ArtworkRepository artworkRepository) {
        this.museumRepository = museumRepository;
        this.exhibitionRepository = exhibitionRepository;
        this.roomRepository = roomRepository;
        this.artworkRepository = artworkRepository;
    }

    public List<Museum> getAllMuseums() {
        return museumRepository.findAll();
    }

    public Optional<Museum> getMuseumById(Long id) {
        return museumRepository.findById(id);
    }

    public Optional<Exhibition> getExhibitionById(Long id) {
        return exhibitionRepository.findById(id);
    }

    public Museum addMuseum(Museum museum) {
        return museumRepository.save(museum);
    }

    public Optional<Exhibition> addExhibition(Long museumId, Exhibition exhibition) {
        Optional<Museum> museumOpt = museumRepository.findById(museumId);
        if (museumOpt.isPresent()) {
            Museum museum = museumOpt.get();
            museum.addExibition(exhibition);
            museumRepository.save(museum);
            return Optional.of(exhibition);
        }
        return Optional.empty();
    }

    public Optional<Room> addRoom(Long exhibitionId, Room room) {
        Optional<Exhibition> exhibitionOpt = exhibitionRepository.findById(exhibitionId);
        if (exhibitionOpt.isPresent()) {
            Exhibition exhibition = exhibitionOpt.get();
            exhibition.addRoom(room);
            exhibitionRepository.save(exhibition);
            return Optional.of(room);
        }
        return Optional.empty();
    }

    public Optional<Artwork> addArtwork(Long roomId, Artwork artwork) {
        Optional<Room> roomOpt = roomRepository.findById(roomId);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.addArtwork(artwork);
            roomRepository.save(room);
            return Optional.of(artwork);
        }
        return Optional.empty();
    }

    public Optional<ContentBlock> addContentBlock(Long artworkId, ContentBlock block) {
        Optional<Artwork> artworkOpt = artworkRepository.findById(artworkId);
        if (artworkOpt.isPresent()) {
            Artwork artwork = artworkOpt.get();
            artwork.addContentBlock(block);
            artworkRepository.save(artwork);
            return Optional.of(block);
        }
        return Optional.empty();
    }

    public Optional<Map<String,Object>> getExhibitionSummary(Long exhibitionId) {
        Optional<Exhibition> exhibitionOpt = exhibitionRepository.findById(exhibitionId);
        if (exhibitionOpt.isPresent()) {
            Exhibition exhibition = exhibitionOpt.get();
            MuseumStatistics stats = new MuseumStatistics();
            exhibition.accept(stats);

            Map<String, Object> summary = new LinkedHashMap<>();
            summary.put("exhibitionTitle", exhibition.getTitle());
            summary.put("totalArtworks", stats.getTotalArtworks());
            summary.put("totalInsuredValue", stats.getTotalInsuredValue());
            summary.put("artworksPerRoom", stats.getArtworksPerRoom());
            return Optional.of(summary);
        }
        return Optional.empty();
    }
}