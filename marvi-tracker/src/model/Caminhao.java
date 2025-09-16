package model;

public class Caminhao {
    
    private int id_caminhao;
    private String placa;
    private String modelo;
    private double capacidade_kg;

    private Motorista motorista;
    
    public Caminhao() {
    }

    public Caminhao(int id_caminhao, String placa, String modelo, double capacidade_kg, Motorista motorista) {
        this.id_caminhao = id_caminhao;
        this.placa = placa;
        this.modelo = modelo;
        this.capacidade_kg = capacidade_kg;
        this.motorista = motorista;
    }

    public int getId_caminhao() {
        return id_caminhao;
    }

    public void setId_caminhao(int id_caminhao) {
        this.id_caminhao = id_caminhao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCapacidade_kg() {
        return capacidade_kg;
    }

    public void setCapacidade_kg(double capacidade_kg) {
        this.capacidade_kg = capacidade_kg;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    @Override
    public String toString() {
        return "Caminhao{" +
                "id_caminhao=" + id_caminhao +
                ", placa='" + placa + '\'' +
                ", modelo='" + modelo + '\'' +
                ", capacidade_kg=" + capacidade_kg +
                ", motorista=" + motorista +
                '}';
    }
}
