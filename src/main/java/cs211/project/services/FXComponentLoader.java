package cs211.project.services;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.reflect.InvocationTargetException;

import cs211.project.component.*;

public class FXComponentLoader {
    private record Node(FXComponent view, FXComponent controller, ArrayList<String> stylesheets) { }

    private static final String ROOT_DIRECTORY = "";
    private static final String WINDOW_TITLE = "";
    private static final Double WINDOW_WIDTH = 1366D;
    private static final Double WINDOW_HEIGHT = 768D;
    private static final BorderPane rootPane = new BorderPane();
    private static final Scene scene = new Scene(rootPane);
    private static final AbstractMap<String, Node> fxComponentMap = new HashMap<>();

    private static String rootDirectory;
    private static String windowTitle;
    private static Double windowWidth;
    private static Double windowHeight;
    private static Stage stage;
    private static Object ref;

    public FXComponentLoader() { }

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

    public static void add(String label, String viewPath, ArrayList<String> stylePaths) {
        add(label, viewPath, "", stylePaths);
    }

    public static void add(String label, String viewPath, String controllerPath, ArrayList<String> stylePaths) {
        Class<? extends FXComponent> viewClass = FXClassLoader.load(String.join(".", rootDirectory, viewPath));
        Class<? extends FXComponent> controllerClass = FXClassLoader.load(String.join(".", rootDirectory, controllerPath));

        try {
            FXComponent view = viewClass.getDeclaredConstructor().newInstance();
            FXComponent controller = controllerClass.getDeclaredConstructor().newInstance();

            ArrayList<String> stylesheets = new ArrayList<>();
            for (String stylePath : stylePaths)
                stylesheets.add(ref.getClass().getResource("/" + String.join("/", rootDirectory.replace('.', '/'), stylePath)).toExternalForm());

            view.initialize();
            fxComponentMap.put(label, new Node(view, controller, stylesheets));
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static void setTop(String label) {
        Node component = fxComponentMap.get(label);
        scene.getStylesheets().addAll(component.stylesheets);
        rootPane.setTop(component.view().getRoot());
    }

    public static void setLeft(String label) {
        Node component = fxComponentMap.get(label);
        scene.getStylesheets().addAll(component.stylesheets);
        rootPane.setLeft(component.view().getRoot());
    }

    public static void setRight(String label) {
        Node component = fxComponentMap.get(label);
        scene.getStylesheets().addAll(component.stylesheets);
        rootPane.setRight(component.view().getRoot());
    }

    public static void setBottom(String label) {
        Node component = fxComponentMap.get(label);
        scene.getStylesheets().addAll(component.stylesheets);
        rootPane.setBottom(component.view().getRoot());
    }

    public static void load(String label) {
        Node component = fxComponentMap.get(label);

        component.controller.setRoot(component.view.getRoot());
        component.controller.initialize();

        rootPane.setCenter(component.view().getRoot());

        scene.getStylesheets().clear();
        scene.getStylesheets().addAll(component.stylesheets);

        stage.setScene(scene);
        stage.setTitle(windowTitle);
        stage.setWidth(windowWidth);
        stage.setHeight(windowHeight);
        stage.show();
    }
}
