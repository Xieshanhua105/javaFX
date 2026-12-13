module mis.javafxbmi {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;

    opens mis.javafxScore to javafx.fxml;
    exports mis.javafxScore;
}
