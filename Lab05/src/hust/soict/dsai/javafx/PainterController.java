package hust.soict.dsai.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.input.MouseEvent;

public class PainterController {

    @FXML
    private Pane drawPane;

    @FXML
    private RadioButton penBtn;

    @FXML
    private RadioButton eraserBtn;

    @FXML
    private Slider sizeSlider;

    @FXML
    public void handleClear() {
        drawPane.getChildren().clear();
    }

    @FXML
    private void handleMouseDragged(MouseEvent event) {
        double size = sizeSlider.getValue();
        Color color = penBtn.isSelected() ? Color.BLACK : Color.WHITE;

        Circle circle = new Circle(event.getX(), event.getY(), size / 2);
        circle.setFill(color);

        drawPane.getChildren().add(circle);
    }
}
