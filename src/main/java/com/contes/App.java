package com.contes;

import com.contes.repository.RegistryRepository;
import com.contes.view.RegistryView;
import com.contes.view_model.RegistryViewModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/contes/login_view.fxml"));

        Parent root = loader.load();
        stage.setScene(new Scene(root));
        stage.setTitle("Login Page - MVVM");
        stage.show();

        RegistryView controller = loader.getController();
        controller.setViewModel(new RegistryViewModel(new RegistryRepository()));
    }

    public static void main( String[] args ){
        launch();
    }
}
