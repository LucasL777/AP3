module Laulanet.Projet_JFX {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;

    opens Laulanet.Projet_JFX to javafx.fxml;
    opens model to javafx.base, javafx.fxml;
    exports Laulanet.Projet_JFX;
}
