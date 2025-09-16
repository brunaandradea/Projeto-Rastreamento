package dao;

import java.util.List;
import model.Motorista;

public interface IMotoristaDAO {
    
    // Método para salvar um novo motorista.
    public void save(Motorista motorista);
    
    // Método para listar todos os motoristas.
    public List<Motorista> getAll();
    
    // Método para atualizar um motorista existente.
    public void update(Motorista motorista);
    
    // Método para deletar um motorista pelo seu ID.
    public void deleteById(int id);

    // Método para buscar um motorista por ID.
    public Motorista getById(int id);
}