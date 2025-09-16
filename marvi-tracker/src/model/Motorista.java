package model;

public class Motorista {

    private int id_motorista;
    private String nome;
    private String cnh;
    private String telefone;

    public Motorista() {

    }

    public Motorista(int id_motorista, String nome, String cnh, String telefone) {
        this.id_motorista = id_motorista;
        this.nome = nome;
        this.cnh = cnh;
        this.telefone = telefone;
    }

    public int getId_motorista() {
        return id_motorista;
    }

    public void setId_motorista(int id_motorista) {
        this.id_motorista = id_motorista;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Motorista{" +
                "id_motorista=" + id_motorista +
                ", nome='" + nome + '\'' +
                ", cnh='" + cnh + '\'' +
                ", telefone='" + telefone + '\'' +
                '}';
    }
}