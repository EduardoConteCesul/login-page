package com.contes.view;

import com.contes.view_model.RegistryViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class RegistryView {

    private RegistryViewModel vm;

    public RegistryView() {}

    @FXML private TextField username;
    @FXML private TextField password;
    @FXML private Button loginButton;
    @FXML private Text textInfo;

    public void setViewModel(RegistryViewModel viewModel) {
        this.vm = viewModel;


        username.textProperty().bindBidirectional(vm.usernameProperty());
        password.textProperty().bindBidirectional(vm.passwordProperty());
        textInfo.textProperty().bindBidirectional(vm.textInfoProperty());

        loginButton.setOnAction(registry -> vm.onLogin());
    }
}
