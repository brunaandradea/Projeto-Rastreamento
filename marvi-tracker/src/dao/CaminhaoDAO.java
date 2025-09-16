package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import exception.DataAccessException;
import exception.IntegrityViolationException;
import exception.ServiceException;
import model.Caminhao;
import model.Motorista;
import util.ConnectionFactory;

public class CaminhaoDAO implements ICaminhaoDAO {

    public void save(Caminhao caminhao) {
    }

    public List<Caminhao> getAll() {
        String sql = "SELECT " +
                     "c.id_caminhao, c.placa, c.modelo, c.capacidade_kg, " +
                     "m.id_motorista, m.nome, m.cnh, m.telefone " +
                     "FROM caminhoes AS c " +
                     "INNER JOIN motoristas AS m ON c.id_motorista = m.id_motorista;";

        List<Caminhao> caminhoes = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Cria um objeto Motorista para a associação.
                Motorista motorista = new Motorista();
                motorista.setId_motorista(rs.getInt("id_motorista"));
                motorista.setNome(rs.getString("nome"));
                motorista.setCnh(rs.getString("cnh"));
                motorista.setTelefone(rs.getString("telefone"));

                // Cria um objeto Caminhao e preenche seus dados.
                Caminhao caminhao = new Caminhao();
                caminhao.setId_caminhao(rs.getInt("id_caminhao"));
                caminhao.setPlaca(rs.getString("placa"));
                caminhao.setModelo(rs.getString("modelo"));
                caminhao.setCapacidade_kg(rs.getDouble("capacidade_kg"));
                
                // Associa o objeto Motorista ao objeto Caminhao.
                caminhao.setMotorista(motorista);

                caminhoes.add(caminhao);
            }
        } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao salvar o caminhao.", ex);
        }

        return caminhoes;
    }

    public void update(Caminhao caminhao) {
        String sql = "UPDATE caminhoes SET placa = ?, modelo = ?, capacidade_kg = ?, id_motorista = ? WHERE id_caminhao = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, caminhao.getPlaca());
            stmt.setString(2, caminhao.getModelo());
            stmt.setDouble(3, caminhao.getCapacidade_kg());
            stmt.setInt(4, caminhao.getMotorista().getId_motorista());
            stmt.setInt(5, caminhao.getId_caminhao());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteByMotoristaId(int motoristaId) {
            String sql = "DELETE FROM caminhoes WHERE id_motorista = ?";

            try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, motoristaId);
                stmt.execute();

                System.out.println("Caminhão associado ao motorista deletado com sucesso!");

            } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao deletar o caminhão.", ex);
        }
        }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM caminhoes WHERE id_caminhao = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Caminhão deletado com sucesso!");
        } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao deletar o motorista.", ex);
        }
    }

    /*
     * Método para buscar um caminhão específico pelo seu ID.
     */
    public Caminhao getById(int caminhaoId) {
        // Query SQL com a cláusula WHERE para buscar um caminhão pelo seu ID.
        String sql = "SELECT " +
                     "c.id_caminhao, c.placa, c.modelo, c.capacidade_kg, " +
                     "m.id_motorista, m.nome, m.cnh, m.telefone " +
                     "FROM caminhoes AS c " +
                     "INNER JOIN motoristas AS m ON c.id_motorista = m.id_motorista " +
                     "WHERE c.id_caminhao = ?";

        Caminhao caminhao = null;
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Seta o ID do caminhão que será buscado.
            stmt.setInt(1, caminhaoId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Cria e preenche o objeto Motorista.
                    Motorista motorista = new Motorista();
                    motorista.setId_motorista(rs.getInt("id_motorista"));
                    motorista.setNome(rs.getString("nome"));
                    motorista.setCnh(rs.getString("cnh"));
                    motorista.setTelefone(rs.getString("telefone"));

                    // Cria e preenche o objeto Caminhao.
                    caminhao = new Caminhao();
                    caminhao.setId_caminhao(rs.getInt("id_caminhao"));
                    caminhao.setPlaca(rs.getString("placa"));
                    caminhao.setModelo(rs.getString("modelo"));
                    caminhao.setCapacidade_kg(rs.getDouble("capacidade_kg"));
                    
                    // Associa o Motorista ao Caminhao.
                    caminhao.setMotorista(motorista);
                }
            }
        } catch (SQLException ex) {
            throw new ServiceException("Erro ao buscar o caminhão por ID. Verifique os dados e a conexão com o banco.", ex);
        }

        return caminhao;
    }
}
