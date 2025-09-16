import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carrega o arquivo FXML do nosso layout de interface.
        Parent root = FXMLLoader.load(getClass().getResource("/view/MotoristaView.fxml"));

        // Cria a cena com o layout carregado.
        Scene scene = new Scene(root);
        
        // Define o título da janela.
        primaryStage.setTitle("Gerenciador de Motoristas");
        
        // Atribui a cena ao palco (Stage) e exibe a janela.
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}