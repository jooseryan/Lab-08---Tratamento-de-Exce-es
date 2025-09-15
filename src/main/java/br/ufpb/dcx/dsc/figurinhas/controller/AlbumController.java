package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.AlbumDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Album;
import br.ufpb.dcx.dsc.figurinhas.services.AlbumService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/api/album")
public class AlbumController {

    private final AlbumService albumService;
    private final ModelMapper modelMapper;

    public AlbumController(AlbumService albumService, ModelMapper modelMapper) {
        this.albumService = albumService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{albumId}")
    public AlbumDTO getAlbum(@PathVariable Long albumId){
        Album a = albumService.getAlbum(albumId);
        return convertToDTO(a);
    }

    @GetMapping
    public List<AlbumDTO> listAlbuns(){
        return albumService.listAlbuns()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public AlbumDTO createAlbum(@PathVariable Long userId,
                                @Valid @RequestBody AlbumDTO albumDTO){
        Album a = convertToEntity(albumDTO);
        Album created = albumService.saveAlbum(a, userId);
        return convertToDTO(created);
    }

    @PutMapping("/{albumId}")
    public AlbumDTO updateAlbum(@PathVariable Long albumId,
                                @Valid @RequestBody AlbumDTO albumDTO){
        Album a = convertToEntity(albumDTO);
        Album updated = albumService.updateAlbum(albumId, a);
        return convertToDTO(updated);
    }

    @DeleteMapping("/{albumId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAlbum(@PathVariable Long albumId){
        albumService.deleteAlbum(albumId);
    }

    private AlbumDTO convertToDTO(Album a) {
        return modelMapper.map(a, AlbumDTO.class);
    }

    private Album convertToEntity(AlbumDTO dto) {
        return modelMapper.map(dto, Album.class);
    }
}
