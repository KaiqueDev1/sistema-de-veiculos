package com.sistemaautomotivo.service;

import com.sistemaautomotivo.model.Veiculo;
import com.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    public Optional<Veiculo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Veiculo cadastrar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public Veiculo atualizar(Long id, Veiculo novosDados) {
        return repository.findById(id).map(v -> {
            v.setMarca(novosDados.getMarca());
            v.setModelo(novosDados.getModelo());
            v.setAno(novosDados.getAno());
            v.setCor(novosDados.getCor());
            v.setPreco(novosDados.getPreco());
            v.setQuilometragem(novosDados.getQuilometragem());
            v.setDisponivel(novosDados.isDisponivel());
            return repository.save(v);
        }).orElseThrow(() -> new RuntimeException("Veículo não encontrado!"));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
