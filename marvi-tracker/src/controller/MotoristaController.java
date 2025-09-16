package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn; // Importe esta classe
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory; // Importe esta classe
import model.Motorista;
import service.MotoristaService;

import java.net.URL;
import java.util.ResourceBundle;

public class MotoristaController {

    private MotoristaService motoristaService = new MotoristaService();

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnAtualizar;
    private Motorista motoristaSelecionado;

    @FXML
    private Button btnDeletar;

    @FXML
    private Button btnLimpar;

    @FXML
    private Button btnSalvar;

    @FXML
    private TableView<Motorista> tblMotoristas;

    @FXML
    private TableColumn<Motorista, Integer> colId;
    @FXML
    private TableColumn<Motorista, String> colNome;
    @FXML
    private TableColumn<Motorista, String> colCnh;
    @FXML
    private TableColumn<Motorista, String> colTelefone;

    @FXML
    private TextField txtCnh;

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtTelefone;

    // Métodos para tratar os cliques nos botões (definidos no FXML com onAction="#handle...")
    @FXML
    void handleSalvar(javafx.event.ActionEvent event) {
        // Lógica para salvar um motorista
        Motorista motorista = new Motorista();
        motorista.setNome(txtNome.getText());
        motorista.setCnh(txtCnh.getText());
        motorista.setTelefone(txtTelefone.getText());

        motoristaService.save(motorista);
        loadMotoristas();
        handleLimpar(event);
    }

    @FXML
    void handleAtualizar(javafx.event.ActionEvent event) {
        // Lógica para atualizar um motorista
        if (motoristaSelecionado != null) {
            motoristaSelecionado.setNome(txtNome.getText());
            motoristaSelecionado.setCnh(txtCnh.getText());
            motoristaSelecionado.setTelefone(txtTelefone.getText());

            motoristaService.update(motoristaSelecionado);
            loadMotoristas();
            handleLimpar(event);
            motoristaSelecionado = null; // Limpa a seleção
        }
    }

    @FXML
    void handleDeletar(javafx.event.ActionEvent event) {
        // Lógica para deletar um motorista
        if (motoristaSelecionado != null) {
            motoristaService.deleteById(motoristaSelecionado.getId_motorista());
            loadMotoristas();
            handleLimpar(event);
            motoristaSelecionado = null; // Limpa a seleção
        }
    }

    @FXML
    void handleLimpar(javafx.event.ActionEvent event) {
        // Lógica para limpar os campos de texto
        txtNome.setText("");
        txtCnh.setText("");
        txtTelefone.setText("");
    }

    // Método para inicializar o controlador
    @FXML
    void initialize() {
        // Configura as colunas da tabela para se vincularem às propriedades da classe Motorista.
        colId.setCellValueFactory(new PropertyValueFactory<>("id_motorista"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCnh.setCellValueFactory(new PropertyValueFactory<>("cnh"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));

        // Adiciona um listener para a seleção da tabela.
        tblMotoristas.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                if (newValue != null) {
                    motoristaSelecionado = newValue;
                    txtNome.setText(newValue.getNome());
                    txtCnh.setText(newValue.getCnh());
                    txtTelefone.setText(newValue.getTelefone());
                }
            });

        // Chama o método que carrega a tabela com os dados do banco.
        loadMotoristas();
    }

    // Adicione o método loadMotoristas() completo.
    private void loadMotoristas() {
        // Pega a lista de motoristas da camada de serviço.
        var motoristas = motoristaService.getAll();
        
        // Limpa a tabela e adiciona a nova lista.
        tblMotoristas.getItems().clear();
        tblMotoristas.getItems().addAll(motoristas);
    }

}