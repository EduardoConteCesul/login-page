package com.contes.view_model;

import com.contes.model.Registry;
import com.contes.repository.RegistryRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class RegistryViewModel {

    private final RegistryRepository repository;

    private final StringProperty username = new SimpleStringProperty();
    private final StringProperty password = new SimpleStringProperty();
    private final StringProperty textInfo = new SimpleStringProperty();


    public RegistryViewModel() {
        this(new RegistryRepository());
    }

    public RegistryViewModel(RegistryRepository repository) {
        this.repository = repository;
    }

    public StringProperty usernameProperty() {
        return username;
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public StringProperty textInfoProperty() {
        return textInfo;
    }

    public void onLogin(){
        if (usernameProperty().get() == null || usernameProperty().get().isEmpty()) return;
        if (passwordProperty().get() == null || passwordProperty().get().isEmpty()) return;

        Registry user = repository.findByUsername(usernameProperty().get());
        if (user == null) {
            textInfoProperty().set("user invalid");
            return;
        }

        if (!user.getPass().equals(passwordProperty().get())) {
            textInfoProperty().set("password invalid");
            return;
        }

        textInfoProperty().set("login successful");
    }

}
