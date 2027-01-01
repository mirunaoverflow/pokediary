module com.example.pokediary {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.naming;
    requires java.desktop;
    // requires spring.security.crypto;

    opens com.example.pokediary to javafx.fxml;
    exports com.example.pokediary;
    exports bdd;
    opens bdd to javafx.fxml;
}