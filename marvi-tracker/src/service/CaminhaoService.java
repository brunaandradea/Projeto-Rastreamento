package service;

import java.util.List;
import model.Caminhao;
import dao.ICaminhaoDAO;
import dao.CaminhaoDAO;

public class CaminhaoService {
    private ICaminhaoDAO caminhaoDAO;

    public CaminhaoService() {
        this.caminhaoDAO = new CaminhaoDAO();
    }

    public void save(Caminhao caminhao) {
        caminhaoDAO.save(caminhao);
    }

    public List<Caminhao> getAll() {
        return caminhaoDAO.getAll();
    }

    public void update(Caminhao caminhao) {
        caminhaoDAO.update(caminhao);
    }

    public void deleteById(int id) {
        caminhaoDAO.deleteById(id);
    }

    public Caminhao getById(int id) {
        return caminhaoDAO.getById(id);
    }

    public void deleteByMotoristaId(int id) {
        caminhaoDAO.deleteById(id);
    }

}
