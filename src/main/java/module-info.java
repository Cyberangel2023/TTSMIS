module main.ttsmis {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.mybatis;
    requires com.baomidou.mybatis.plus.core;
    requires java.sql;

    opens main.ttsmis to javafx.fxml;
    exports main.ttsmis;
}