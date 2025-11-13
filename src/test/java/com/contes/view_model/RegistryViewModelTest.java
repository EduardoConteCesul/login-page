package com.contes.view_model;

import com.contes.model.Registry;
import com.contes.repository.RegistryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegistryViewModelTest {

    private RegistryRepository mockRepository;
    private RegistryViewModel viewModel;

    @BeforeEach
    void setUp() {
        mockRepository = mock(RegistryRepository.class);
        viewModel = new RegistryViewModel(mockRepository);
        doNothing().when(mockRepository).insert(any(Registry.class));
    }

    @Test
    @DisplayName("Deve validar o username informado e mostrar mensagem de usuario invalido")
    void onLogin_deveMostrarMensagemDeUsuarioInvalido() {

        // Arrange
        when(mockRepository.findByUsername(anyString())).thenReturn(null);

        // Simula o que o usuario digitou na tela
        viewModel.usernameProperty().set("conte");
        viewModel.passwordProperty().set("1234");

        // Act
        viewModel.onLogin();

        // Assert
        assertEquals("user invalid", viewModel.textInfoProperty().get(), "O usuário informado é valido");
    }

    @Test
    @DisplayName("Deve validar a password informada e mostrar mensagem de senha invalida")
    void onLogin_deveMostrarMensagemDeSenhaInvalida() {
        // Arrange
        Registry user = new Registry("eduardo", "senhaCerta");
        when(mockRepository.findByUsername("eduardo")).thenReturn(user);

        // Simula o que o usuario digitou na tela
        viewModel.usernameProperty().set("eduardo");
        viewModel.passwordProperty().set("errada");

        // Act
        viewModel.onLogin();

        // Assert
        assertEquals("password invalid", viewModel.textInfoProperty().get(), "senha informada é valida");
    }

    @Test
    @DisplayName("Deve executar login com sucesso e retornar mensagem de sucesso")
    void onLogin_deveMostrarMensagemDeLoginComSucesso() {
        // Arrange
        Registry user = new Registry("eduardo", "1234");
        when(mockRepository.findByUsername("eduardo")).thenReturn(user);

        // Simula o que o usuario digitou na tela
        viewModel.usernameProperty().set("eduardo");
        viewModel.passwordProperty().set("1234");

        // Act
        viewModel.onLogin();

        // Assert
        assertEquals("login successful", viewModel.textInfoProperty().get(), "retorno invalido");
    }

    @Test
    @DisplayName("Não deve executar nada quando tentar fazer login sem passar os dados")
    void onLogin_naoDeveExecutarLoginQuandoUsuarioOuSenhaVazios() {
        viewModel.usernameProperty().set("");
        viewModel.passwordProperty().set("");

        // Segurança
        when(mockRepository.findByUsername(anyString())).thenReturn(null);

        viewModel.onLogin();

        verify(mockRepository, times(0)).findByUsername(anyString());


    }
}
