package service;

import dao.IMotoristaDAO;
import dao.MotoristaDAO;
import model.Motorista;
import java.util.List;

public class MotoristaService {

    // A camada de servico se comunica com o DAO, não com o banco de dados diretamente.
    private IMotoristaDAO motoristaDAO;

    // O construtor inicializa o DAO.
    public MotoristaService() {
        this.motoristaDAO = new MotoristaDAO();
    }

    // Método para salvar um motorista.
    public void save(Motorista motorista) {
        // Futuramente, regras de negocio podem ser adicionadas aqui.
        motoristaDAO.save(motorista);
    }

    // Método para listar todos os motoristas.
    public List<Motorista> getAll() {
        return motoristaDAO.getAll();
    }

    // Método para atualizar um motorista.
    public void update(Motorista motorista) {
        // Futuramente, regras de negocio de validacao podem ser adicionadas aqui.
        motoristaDAO.update(motorista);
    }

    // Método para deletar um motorista.
    public void deleteById(int id) {
        motoristaDAO.deleteById(id);
    }
    
    // Método para buscar um motorista por ID.
    public Motorista getById(int id) {
        return motoristaDAO.getById(id);
    }
}