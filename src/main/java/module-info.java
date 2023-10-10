module cs211.project.cs211661project {
    requires javafx.controls;
    requires javafx.fxml;
    requires fontawesomefx;
    requires org.apache.commons.io;
    requires opencsv;
    requires org.reflections;
    requires bcrypt;
    requires commons.text;
    requires org.glavo.png.javafx;
    
    
    opens cs211.project.cs211661project to javafx.fxml;
    exports cs211.project.cs211661project;
    exports cs211.project.component;
    opens cs211.project.component to javafx.fxml;
}