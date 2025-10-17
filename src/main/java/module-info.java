module org.uniquindio.edu.co.poo.taller4_2motos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens org.uniquindio.edu.co.poo.taller4_2motos to javafx.fxml;
    exports org.uniquindio.edu.co.poo.taller4_2motos;
}