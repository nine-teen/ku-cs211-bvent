package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.services.FXResourceLoader;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class TutorialController extends FXController {
    private VBox vBox;
    private HBox hBox;
    private Label numPage;
    private ScrollPane scrollPane;
    private FXButton next;
    private FXButton prev;
    private ArrayList<ImageView> imageViews = new ArrayList<ImageView>();
    private int index = 0;
    
    @Override
    public void initialize() {
        super.initialize();
        
        hBox = (HBox) getRoot().lookup("#hBox");
        vBox = (VBox) getRoot().lookup("#vBox");
        scrollPane = (ScrollPane) getRoot().lookup("#scrollPane");
        next = (FXButton) getRoot().lookup("#next");
        prev = (FXButton) getRoot().lookup("#prev");
        numPage = (Label) getRoot().lookup("#numPage");

        Path path = new FXResourceLoader().load("/cs211/project/assets/document/tutorial.pdf").get(0);
        File file = new File(path.toUri());
        PDDocument document;
        
        try {
            document = Loader.loadPDF(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        PDFRenderer pdfRenderer = new PDFRenderer(document);
        
        for (int page = 0; page < document.getNumberOfPages(); ++page) {
            BufferedImage pI = null;
            try {
                pI = pdfRenderer.renderImageWithDPI(page, 90);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Image im = SwingFXUtils.toFXImage(pI, null);
            ImageView iV = new ImageView(im);
            imageViews.add(iV);
        }
        
        showImage();
        
        next.setOnAction(mouseEvent -> {
            if (index < imageViews.size() - 1) {
                index++;
                showImage();
            }
        });
        
        prev.setOnAction(mouseEvent -> {
            if (index > 0) {
                index--;
                showImage();
            }
        });
        
        try {
            document.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    private void showImage() {
        vBox.getChildren().clear();
        vBox.getChildren().add(imageViews.get(index));
        numPage.setText("" + (index + 1));
    }
}
