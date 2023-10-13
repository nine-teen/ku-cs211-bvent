module cs211.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires fontawesomefx;
    requires org.apache.commons.io;
    requires opencsv;
    requires org.reflections;
    requires bcrypt;
    requires commons.text;
    requires org.glavo.png.javafx;
    requires org.apache.pdfbox;
    requires java.desktop;
    requires javafx.swing;
    
    
    opens cs211.project.cs211661project to javafx.fxml;
    exports cs211.project.cs211661project;
    exports cs211.project.component;
    opens cs211.project.component to javafx.fxml;
}