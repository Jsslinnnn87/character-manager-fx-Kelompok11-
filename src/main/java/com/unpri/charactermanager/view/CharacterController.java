package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label countLabel;
    @FXML private Label avgLevelLabel;
    @FXML private Label statusLabel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        typeCombo.setItems(FXCollections.observableArrayList(CharacterType.values()));
        levelSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        levelSpinner.setEditable(true);
        refreshList();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    public void handleReset() {
        nameField.clear();
        typeCombo.getSelectionModel().clearSelection();
        levelSpinner.getValueFactory().setValue(1);
        messageLabel.setText("");
    }

    @FXML
    public void handleSave() {
        if (manager == null) {
            messageLabel.setText("Manager belum siap");
            return;
        }

        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        if (name.isEmpty()) {
            messageLabel.setText("Nama wajib diisi");
            return;
        }

        CharacterType type = typeCombo.getValue();
        if (type == null) {
            messageLabel.setText("Role wajib dipilih");
            return;
        }

        Integer level = levelSpinner.getValue();
        if (level == null) {
            messageLabel.setText("Level harus 1-99");
            return;
        }

        if (manager.isNameTaken(name)) {
            messageLabel.setText("Nama sudah digunakan");
            return;
        }

        try {
            Character character = new Character(name, type, level);
            if (manager.addCharacter(character)) {
                messageLabel.setText("Karakter berhasil disimpan");
                refreshList();
            } else {
                messageLabel.setText("Nama sudah digunakan");
            }
        } catch (IllegalArgumentException ex) {
            messageLabel.setText(ex.getMessage());
        }
    }
}