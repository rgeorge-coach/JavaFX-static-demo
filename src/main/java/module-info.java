module com.javafx.sandbox.javafxstaticdemo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.javafx.sandbox.javafxstaticdemo to javafx.fxml;
    exports com.javafx.sandbox.javafxstaticdemo;
}