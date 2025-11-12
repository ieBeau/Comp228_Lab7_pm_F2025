package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

class CustomHorizontalTop extends HBox {
    public CustomHorizontalTop() {

        setAlignment(Pos.CENTER);

        setSpacing(15);
        setPadding(new Insets(15, 5, 5, 5));

        // Create Application Title
        Text title = new Text("Employment Application");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        getChildren().add(title);

    }
}
