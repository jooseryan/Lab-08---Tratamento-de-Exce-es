package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exceptions.ResourceNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.repository.FigurinhaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FigurinhaService {

    private final FigurinhaRepository figurinhaRepository;

    public FigurinhaService(FigurinhaRepository figurinhaRepository) {
        this.figurinhaRepository = figurinhaRepository;
    }

    public Figurinha getFigurinha(Long id) {
        return figurinhaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Figurinha com ID " + id + " não encontrada"));
    }

    public List<Figurinha> listFigurinhas() {
        return figurinhaRepository.findAll();
    }

    public Figurinha saveFigurinha(Figurinha f) {
        return figurinhaRepository.save(f);
    }

    public void deleteFigurinha(Long id) {
        if (!figurinhaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Figurinha com ID " + id + " não encontrada");
        }
        figurinhaRepository.deleteById(id);
    }

    public Figurinha updateFigurinha(Long id, Figurinha f) {
        Figurinha toUpdate = figurinhaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Figurinha com ID " + id + " não encontrada"));

        toUpdate.setSelecao(f.getSelecao());
        toUpdate.setNome(f.getNome());
        return figurinhaRepository.save(toUpdate);
    }
}
