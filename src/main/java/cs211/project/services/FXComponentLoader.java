package cs211.project.services;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

import java.util.*;
import java.lang.reflect.InvocationTargetException;

import cs211.project.component.*;
import javafx.util.Duration;

public class FXComponentLoader {
    public enum RootLayout { TOP, LEFT, CENTER, RIGHT, BOTTOM }
    private record Node(FXComponent view, FXComponent controller, ArrayList<String> styleLabels) { }

    private static final String ROOT_DIRECTORY = "";
    private static final String WINDOW_TITLE = "";
    private static final Double WINDOW_WIDTH = 1366D;
    private static final Double WINDOW_HEIGHT = 768D;
    private static final BorderPane rootPane = new BorderPane();
    private static final StackPane stackPane = new StackPane(rootPane);
    private static final Scene scene = new Scene(stackPane);
    private static final AbstractMap<String, Node> fxComponentMap = new HashMap<>();
    private static final AbstractMap<RootLayout, Node> rootLayoutComponentMap = new HashMap<>();

    private static String rootDirectory;
    private static String windowTitle;
    private static Double windowWidth;
    private static Double windowHeight;
    private static Stage stage;
    private static Object ref;

    public FXComponentLoader() {
        stackPane.setId("stackPane");
    }

    public static void bind(Object ref, Stage stage) {
        bind(ref, stage, ROOT_DIRECTORY, WINDOW_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    public static void bind(Object ref, Stage stage, String root) {
        bind(ref, stage, root, WINDOW_TITLE, WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    public static void bind(Object ref, Stage stage, String root, String title) {
        bind(ref, stage, root, title, WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    public static void bind(Object ref, Stage stage, String root, Double width, Double height) {
        bind(ref, stage, root, WINDOW_TITLE, width, height);
    }

    public static void bind(Object ref, Stage stage, String root, String title, Double width, Double height) {
        FXComponentLoader.ref = ref;
        FXComponentLoader.stage = stage;
        FXComponentLoader.rootDirectory = root;
        FXComponentLoader.windowTitle = title;
        FXComponentLoader.windowWidth = width;
        FXComponentLoader.windowHeight = height;
    }

    public static void add(String label, String viewPath) {
        add(label, viewPath, "", new ArrayList<>());
    }

    public static void add(String label, String viewPath, String controllerPath) {
        add(label, viewPath, controllerPath, new ArrayList<>());
    }

    public static void add(String label, String viewPath, ArrayList<String> styleLabels) {
        add(label, viewPath, "", styleLabels);
    }

    public static void add(String label, String viewPath, String controllerPath, ArrayList<String> styleLabels) {
        Class<? extends FXComponent> viewClass = FXClassLoader.load(String.join(".", rootDirectory, viewPath));
        Class<? extends FXComponent> controllerClass = FXClassLoader.load(String.join(".", rootDirectory, controllerPath));

        try {
            FXComponent view = viewClass.getDeclaredConstructor().newInstance();
            FXComponent controller = controllerClass.getDeclaredConstructor().newInstance();

            view.initialize();
            fxComponentMap.put(label, new Node(view, controller, styleLabels));
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    public static void set(String label, RootLayout layout) {
        Node node = fxComponentMap.get(label);

        switch (layout) {
            case TOP -> rootPane.setTop(node.view.getRoot());
            case LEFT -> rootPane.setLeft(node.view.getRoot());
            case CENTER -> rootPane.setCenter(node.view.getRoot());
            case RIGHT -> rootPane.setRight(node.view.getRoot());
            case BOTTOM -> rootPane.setBottom(node.view.getRoot());
        }

        if (rootLayoutComponentMap.get(layout) != null)
            StylesheetLoader.remove(rootLayoutComponentMap.get(layout).styleLabels);

        StylesheetLoader.load(node.styleLabels, true);

        node.controller.setRoot(node.view.getRoot());
        node.controller.initialize();

        scene.getStylesheets().clear();
        StylesheetLoader.stylesheets.values().forEach(n -> scene.getStylesheets().add(n.style));

        rootLayoutComponentMap.put(layout, node);
    }

    public static void push(Region region) {
        Pane filter = new Pane();
        filter.getStyleClass().add("filter");
        filter.setOpacity(0);
        region.setScaleX(0.75);
        region.setScaleY(0.75);

        ScaleTransition scaleUp = new ScaleTransition(Duration.seconds(0.25), region);
        scaleUp.setToX(1);
        scaleUp.setToY(1);
        scaleUp.play();

        stackPane.getChildren().addAll(filter, region);
        FadeTransition fadeTransition = new FadeTransition(Duration.seconds(0.25), filter);
        fadeTransition.setToValue(1);
        fadeTransition.play();

        filter.setOnMouseClicked(event -> {
            boolean isCompleted = (boolean) region.getProperties().get("completed");
            if (isCompleted) {
                pop();
                filter.setOnMouseClicked(null);
            }
        });
    }

    public static void pop() {
        if (stackPane.getChildren().size() > 1) {
            Region regionToRemove = (Region) stackPane.getChildren().get(stackPane.getChildren().size() - 1);

            ScaleTransition scaleDown = new ScaleTransition(Duration.seconds(0.25), regionToRemove);
            scaleDown.setToX(0.75);
            scaleDown.setToY(0.75);

            FadeTransition fadeTransition = new FadeTransition(Duration.seconds(0.25), stackPane.getChildren().get(stackPane.getChildren().size() - 2));
            fadeTransition.setToValue(0);
            fadeTransition.setOnFinished(event -> {
                stackPane.getChildren().remove(stackPane.getChildren().size() - 1);
                stackPane.getChildren().remove(stackPane.getChildren().size() - 1);
            });

            scaleDown.play();
            fadeTransition.play();
        }
    }

    public static void load() {
        stage.setScene(scene);
        stage.setTitle(windowTitle);
        stage.setWidth(windowWidth);
        stage.setHeight(windowHeight);
        stage.show();
    }

    public static class StylesheetLoader {
        private record Node(String style, Boolean sync) { }

        private static final AbstractMap<String, Node> stylesheets = new HashMap<>();
        private static final AbstractMap<String, String> stylesheetMap = new HashMap<>();

        public static void add(String label, String stylePath) {
            stylesheetMap.put(label, ref.getClass().getResource("/" + String.join("/", rootDirectory.replace('.', '/'), stylePath)).toExternalForm());
        }

        public static void load(String label) {
            load(label, false);
        }

        private static void load(String label, Boolean sync) {
            stylesheets.putIfAbsent(label, new Node(stylesheetMap.get(label), sync));
        }

        public static void load(ArrayList<String> labels) {
            load(labels, false);
        }

        private static void load(ArrayList<String> labels, Boolean sync) {
            for (String label : labels)
                load(label, sync);
        }

        public static void remove(String label) {
            if (stylesheets.get(label).sync)
                stylesheets.remove(label);
        }

        public static void remove(ArrayList<String> labels) {
            for (String label : labels)
                remove(label);
        }
    }
}
