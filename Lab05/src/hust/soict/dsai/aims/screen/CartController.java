package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.exception.PlayerException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class CartController {

    @FXML
    private TableView<Media> tblMedia;

    @FXML
    private TableColumn<Media, String> colTitle;

    @FXML
    private TableColumn<Media, String> colCategory;

    @FXML
    private TableColumn<Media, Float> colCost;

    @FXML
    private Label lblTotal;

    private ObservableList<Media> cartItems;

    @FXML
    public void initialize() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("cost"));
    }

    public void setCart(ObservableList<Media> items) {
        cartItems = items;
        tblMedia.setItems(cartItems);
        updateTotal();
    }

    private void updateTotal() {
        float total = 0;
        for (Media m : cartItems) {
            total += m.getCost();
        }
        lblTotal.setText(String.valueOf(total));
    }

    @FXML
    void btnRemovePressed() {
        Media selected = tblMedia.getSelectionModel().getSelectedItem();
        if (selected != null) {
            cartItems.remove(selected);
            updateTotal();
        }
    }

    @FXML
    void btnPlayPressed() {
        Media selected = tblMedia.getSelectionModel().getSelectedItem();
        try {
            if (selected instanceof hust.soict.dsai.aims.media.Playable) {
                ((hust.soict.dsai.aims.media.Playable) selected).play();
            }
        } catch (PlayerException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText(e.getMessage());
            alert.show();
        }
    }
}
