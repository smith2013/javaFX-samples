package application;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MyUITest extends ApplicationTest {

    @Override
    public void start(Stage stage) {
        Button button = new Button("Click me!");
        button.setOnAction(e -> button.setText("Clicked!"));
        stage.setScene(new Scene(new StackPane(button), 200, 100));
        stage.show();
    }

    @Test
    void testButtonClick() {
        clickOn("Click me!");
        verifyThat(".button", hasText("Clicked!"));
    }
}
