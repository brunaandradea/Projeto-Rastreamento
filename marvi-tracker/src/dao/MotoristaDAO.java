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
import model.Motorista;
import util.ConnectionFactory;

public class MotoristaDAO implements IMotoristaDAO {

    @Override
    public Motorista getById(int id) {
        String sql = "SELECT * FROM motoristas WHERE id_motorista = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Motorista motorista = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                motorista = new Motorista();
                motorista.setId_motorista(rs.getInt("id_motorista"));
                motorista.setNome(rs.getString("nome"));
                motorista.setCnh(rs.getString("cnh"));
                motorista.setTelefone(rs.getString("telefone"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar motorista por ID: ", e);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }

        return motorista;
    }
    
    public void save(Motorista motorista) {
        
        String sql = "INSERT INTO motoristas(nome, cnh, telefone) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();

            stmt = conn.prepareStatement(sql);

            stmt.setString(1, motorista.getNome());
            stmt.setString(2, motorista.getCnh());
            stmt.setString(3, motorista.getTelefone());

            stmt.executeUpdate();

            System.out.println("Motorista salvo com sucesso!");
        } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao salvar o motorista.", ex);
        }
    }

    public List<Motorista> getAll() {
        String sql = "SELECT * FROM motoristas";

        List<Motorista> motoristas = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Motorista motorista = new Motorista();
                motorista.setId_motorista(rs.getInt("id_motorista"));
                motorista.setNome(rs.getString("nome"));
                motorista.setCnh(rs.getString("cnh"));
                motorista.setTelefone(rs.getString("telefone"));

                motoristas.add(motorista);
            }
        } catch (SQLException ex) {
            throw new ServiceException("Erro ao buscar o motorista. Verifique os dados e a conexão com o banco.", ex);
        } finally {
            ConnectionFactory.closeConnection(conn, stmt);
        }

        return motoristas;
    }

    public void update(Motorista motorista) {
        String sql = "UPDATE motoristas SET nome = ?, cnh = ?, telefone = ? WHERE id_motorista = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, motorista.getNome());
            stmt.setString(2, motorista.getCnh());
            stmt.setString(3, motorista.getTelefone());
            stmt.setInt(4, motorista.getId_motorista());
            stmt.execute();
            System.out.println("Motorista atualizado com sucesso!");

        } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao atualizar o motorista.", ex);
        }
    }

    public void deleteById(int motoristaId) {
        String sql = "DELETE FROM motoristas WHERE id_motorista = ?";

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setInt(1, motoristaId);

            stmt.execute();
            System.out.println("Motorista deletado com sucesso!");
        } catch (SQLException ex) {
            // Verifica se o erro é de integridade de dados (código SQL 23)
            if (ex.getSQLState().startsWith("23")) {
                throw new IntegrityViolationException("Erro de duplicação: Verifique se a CNH já existe.", ex);
            }
            // Para qualquer outro tipo de erro, lança uma exceção de acesso a dados genérica
            throw new DataAccessException("Erro ao deletar o motorista.", ex);
        }
    }
}
