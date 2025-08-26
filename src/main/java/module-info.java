module com.yoselinsystems.lineas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yoselinsystems.lineas to javafx.fxml;
    exports com.yoselinsystems.lineas;
    exports com.yoselinsystems.lineas.controller;
    opens com.yoselinsystems.lineas.controller to javafx.fxml;
}