package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.FigurinhaDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.services.FigurinhaService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/api/figurinha")
public class FigurinhaController {

    private final FigurinhaService figurinhaService;
    private final ModelMapper modelMapper;

    public FigurinhaController(FigurinhaService figurinhaService, ModelMapper modelMapper) {
        this.figurinhaService = figurinhaService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/{figurinhaId}")
    public FigurinhaDTO getFigurinha(@PathVariable Long figurinhaId){
        Figurinha f = figurinhaService.getFigurinha(figurinhaId);
        return convertToDTO(f);
    }

    @GetMapping
    public List<FigurinhaDTO> listFigurinhas(){
        return figurinhaService.listFigurinhas()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FigurinhaDTO createFigurinha(@Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha created = figurinhaService.saveFigurinha(f);
        return convertToDTO(created);
    }

    @PutMapping("/{figurinhaId}")
    public FigurinhaDTO updateFigurinha(@PathVariable Long figurinhaId,
                                        @Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha updated = figurinhaService.updateFigurinha(figurinhaId, f);
        return convertToDTO(updated);
    }

    @DeleteMapping("/{figurinhaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFigurinha(@PathVariable Long figurinhaId){
        figurinhaService.deleteFigurinha(figurinhaId);
    }

    private FigurinhaDTO convertToDTO(Figurinha f) {
        return modelMapper.map(f, FigurinhaDTO.class);
    }

    private Figurinha convertToEntity(FigurinhaDTO dto) {
        return modelMapper.map(dto, Figurinha.class);
    }
}
