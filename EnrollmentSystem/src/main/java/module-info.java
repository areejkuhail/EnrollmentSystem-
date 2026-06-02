module com.task.enrollmentsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens controllers to javafx.fxml;
    opens app to javafx.graphics;
}