package aulaStageScene;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AulaStageScene extends Application{

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Stage e Scene - Ex 01");
    
        Label lbl = new Label("Olá, Java FX!");
        Button btn = new Button("Trocar texto");

        btn.setOnAction(e -> lbl.setText("Você clicou no botão"));

        VBox root = new VBox(12, lbl, btn);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 250);

        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
    }
    
}