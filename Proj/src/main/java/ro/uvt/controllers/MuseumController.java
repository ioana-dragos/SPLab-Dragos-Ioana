package ro.uvt.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.uvt.models.*;
import ro.uvt.services.MuseumsService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class MuseumController {

    private final MuseumsService museumsService;

    public MuseumController(MuseumsService museumsService) {
        this.museumsService = museumsService;
    }

    @GetMapping("/museums")
    public List<Museum> getAllMuseums() {
        return museumsService.getAllMuseums();
    }

    @GetMapping("/museums/{id}")
    public ResponseEntity<Museum> getMuseumById(@PathVariable Long id) {
        Optional<Museum> museum = museumsService.getMuseumById(id);
        if (museum.isPresent()) {
            return ResponseEntity.ok(museum.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/exhibitions/{id}")
    public ResponseEntity<Exhibition> getExhibitionById(@PathVariable Long id) {
        Optional<Exhibition> exhibition = museumsService.getExhibitionById(id);
        if (exhibition.isPresent()) {
            return ResponseEntity.ok(exhibition.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/museums")
    public Museum addMuseum(@RequestBody Museum museum) {
        return museumsService.addMuseum(museum);
    }

    @PostMapping("/museums/{museumId}/exhibitions")
    public ResponseEntity<Exhibition> addExhibition(@PathVariable Long museumId, @RequestBody Exhibition exhibition) {
        Optional<Exhibition> created = museumsService.addExhibition(museumId, exhibition);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/exhibitions/{exhibitionId}/rooms")
    public ResponseEntity<Room> addRoom(@PathVariable Long exhibitionId, @RequestBody Room room) {
        Optional<Room> created = museumsService.addRoom(exhibitionId, room);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/rooms/{roomId}/artworks")
    public ResponseEntity<Artwork> addArtwork(@PathVariable Long roomId, @RequestBody Artwork artwork) {
        Optional<Artwork> created = museumsService.addArtwork(roomId, artwork);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/artworks/{artworkId}/text")
    public ResponseEntity<ContentBlock> addText(@PathVariable Long artworkId, @RequestBody TextBlock block) {
        Optional<ContentBlock> created = museumsService.addContentBlock(artworkId, block);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/artworks/{artworkId}/image")
    public ResponseEntity<ContentBlock> addImageBlock(@PathVariable Long artworkId, @RequestBody ImageBlock block) {
        Optional<ContentBlock> created = museumsService.addContentBlock(artworkId, block);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/artworks/{artworkId}/value")
    public ResponseEntity<ContentBlock> addValueBlock(@PathVariable Long artworkId, @RequestBody ValueBlock block) {
        Optional<ContentBlock> created = museumsService.addContentBlock(artworkId, block);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/artworks/{artworkId}/year")
    public ResponseEntity<ContentBlock> addYear(@PathVariable Long artworkId, @RequestBody YearBlock block) {
        Optional<ContentBlock> created = museumsService.addContentBlock(artworkId, block);
        if (created.isPresent()) {
            return ResponseEntity.ok(created.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/exhibitions/{id}/summary")
    public ResponseEntity<Map> getExhibitionSummary(@PathVariable Long id) {
        var summary = museumsService.getExhibitionSummary(id);
        if (summary.isPresent()) {
            return ResponseEntity.ok(summary.get());
        }
        return ResponseEntity.notFound().build();
    }
}