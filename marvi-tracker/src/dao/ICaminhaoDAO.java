package dao;

import model.Caminhao;
import java.util.List;

public interface ICaminhaoDAO {
    public void save(Caminhao caminhao);
    public List<Caminhao> getAll();
    public void update(Caminhao caminhao);
    public void deleteById(int id);
    public Caminhao getById(int id);

}
