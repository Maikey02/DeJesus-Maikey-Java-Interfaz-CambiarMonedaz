import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;



public class App extends Application{


    @Override
    public void start(Stage stage) throws Exception
    {

        //Cargar Archivos FXML y los vuelvo objetos De Veida (NO puede Faltar o no corre la vaina)
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/Conversor.fxml"));
        Parent root = loader.load();

        //La jodia Escena
        Scene scene = new Scene(root, 400, 500);


        stage.setTitle("Conversor De Cualto");
        stage.setScene(scene);
        stage.show();

    }


    //Aqui Se Prende La Vaina=
    public static void main(String[] args) 
    {
        launch(args);    
    }
}
