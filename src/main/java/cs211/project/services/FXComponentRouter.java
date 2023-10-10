package cs211.project.services;

import java.nio.file.Path;

import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.stream.Collectors;

import java.lang.reflect.InvocationTargetException;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.application.Platform;
import javafx.application.Application;

import javafx.beans.property.*;
import javafx.beans.binding.Bindings;

import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;
import javafx.collections.MapChangeListener;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

import javafx.stage.Stage;

import javafx.util.Duration;

import cs211.project.component.FXView;
import cs211.project.component.FXController;

public class FXComponentRouter {
    public enum Layout { TOP, LEFT, CENTER, RIGHT, BOTTOM }
    public record Component(FXView view, FXController controller, String cssLabel) { }

    private static final String WINDOW_TITLE = "";
    private static final Double WINDOW_WIDTH = 1366D;
    private static final Double WINDOW_HEIGHT = 768D;

    private static final BorderPane borderPane = new BorderPane();
    private static final StackPane root = new StackPane(borderPane);
    private static final Scene scene = new Scene(root);

    private static final Map<String, Component> labelComponentMap = new HashMap<>();
    private static final Map<Layout, ObjectProperty<Node>> borderPaneLayoutPropertyMap = new HashMap<>();

    private static final StringProperty title = new SimpleStringProperty();
    private static final DoubleProperty width = new SimpleDoubleProperty();
    private static final DoubleProperty height = new SimpleDoubleProperty();
    private static final ObservableMap<Layout, Component> layoutComponentMap = FXCollections.observableMap(new HashMap<>());

    private static Stage stage;
    private static Application application;

    static {
        setTitle(WINDOW_TITLE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        borderPaneLayoutPropertyMap.put(Layout.TOP, borderPane.topProperty());
        borderPaneLayoutPropertyMap.put(Layout.LEFT, borderPane.leftProperty());
        borderPaneLayoutPropertyMap.put(Layout.CENTER, borderPane.centerProperty());
        borderPaneLayoutPropertyMap.put(Layout.RIGHT, borderPane.rightProperty());
        borderPaneLayoutPropertyMap.put(Layout.BOTTOM, borderPane.bottomProperty());

        layoutComponentMap.addListener((MapChangeListener<Layout, Component>) change -> {
            if (change.wasRemoved()) {
                borderPaneLayoutPropertyMap.get(change.getKey()).set(null);
            }

            if (change.wasAdded()) {
                borderPaneLayoutPropertyMap.get(change.getKey()).set(change.getValueAdded().view().getRoot());
            }
        });
    }

    public static void bind(Application application, Stage stage) {
        FXComponentRouter.application = application;
        FXComponentRouter.stage = stage;
    }

    public static void add(String viewPkg, String controllerPkg, String cssPath) {
        final Pattern viewPattern = Pattern.compile("\\b(?<label>\\w+)\\b");

        final Set<Class<? extends FXView>> viewClassSet = new FXClassLoader<>(FXView.class).load(viewPkg);
        final Set<Class<? extends FXController>> controllerClassSet = new FXClassLoader<>(FXController.class).load(controllerPkg);

        viewClassSet.forEach(viewClass -> {
            final Matcher viewMatcher = viewPattern.matcher(viewClass.getSimpleName());

            if (viewMatcher.matches()) {
                StringTokenizer tokenizer = text -> text.split("(?=\\p{Upper})");
                String label = viewMatcher.group("label");

                try {
                    final FXView view = viewClass.getDeclaredConstructor().newInstance();
                    final FXController controller = controllerClassSet.stream().filter(controllerClass -> controllerClass.getSimpleName().equals(label+"Controller")).collect(Collectors.collectingAndThen(Collectors.toList(), controllerClassList -> {
                        try {
                            return controllerClassList.size() == 1 ? controllerClassList.get(0).getDeclaredConstructor().newInstance() : new FXController();
                        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                            throw new RuntimeException(e);
                        }
                    }));

                    Bindings.bindBidirectional(view.rootProperty(), controller.rootProperty());

                    view.initialize();

                    labelComponentMap.put(FXUtils.textNormalize(label, tokenizer, FXUtils.TextFormat.LOWER_CAMEL_CASE), new Component(view, controller, FXUtils.textNormalize(label, tokenizer, FXUtils.TextFormat.KEBAB_CASE)));
                } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        CSSManager.add(cssPath, true);
    }

    public static void set(String label, Layout layout) {
        set(label, layout, null);
    }

    public static void set(String label, Layout layout, Object data) {
        if (layoutComponentMap.get(layout) != null) {
            layoutComponentMap.get(layout).view.setLoaded(false);
            CSSManager.remove(layoutComponentMap.get(layout).cssLabel);
        }

        if (label == null || label.isEmpty()) {
            layoutComponentMap.remove(layout);
        } else {
            Component component = labelComponentMap.get(label);
            component.view.setLoaded(true);

            component.controller.setData(data);

            Thread thread = new Thread(() -> {
                try {
                    Thread.sleep(300);
                    Platform.runLater(component.controller::initialize);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            thread.start();

            layoutComponentMap.put(layout, component);
            CSSManager.load(component.cssLabel);

            scene.getStylesheets().clear();
            CSSManager.get().forEach(path -> scene.getStylesheets().add(path));
        }
    }

    public static void push(Node content) {
        final Node filter = new Pane();
        
        filter.getStyleClass().add("filter");
        
        FXAnimation animation = new FXAnimation();
        
        animation.add(
                new KeyFrame(
                        Duration.ZERO,
                        new KeyValue(content.scaleXProperty(), 0.75),
                        new KeyValue(content.scaleYProperty(), 0.75),
                        new KeyValue(filter.opacityProperty(), 0)
                ),
                new KeyFrame(
                        Duration.seconds(0.22),
                        new KeyValue(content.scaleXProperty(), 1),
                        new KeyValue(content.scaleYProperty(), 1),
                        new KeyValue(filter.opacityProperty(), 1)
                )
        );
        
        root.getChildren().addAll(filter, content);
        
        animation.start();
        
        filter.setOnMouseClicked(event -> {
            boolean isCompleted = (boolean) content.getProperties().get("completed");
            if (isCompleted) {
                pop();
                filter.setOnMouseClicked(null);
            }
        });
    }
    
    public static void pop() {
        if (root.getChildren().size() > 2) {
            final Node content = root.getChildren().get(root.getChildren().size() - 1);
            final Node filter = root.getChildren().get(root.getChildren().size() - 2);
            final FXAnimation animation = new FXAnimation();
            
            animation.add(
                    new KeyFrame(
                            Duration.ZERO,
                            new KeyValue(content.scaleXProperty(), 1),
                            new KeyValue(content.scaleYProperty(), 1),
                            new KeyValue(filter.opacityProperty(), 1)
                    ),
                    new KeyFrame(
                            Duration.seconds(0.10),
                            new KeyValue(content.scaleXProperty(), 0.75),
                            new KeyValue(content.scaleYProperty(), 0.75),
                            new KeyValue(filter.opacityProperty(), 0)
                    )
            );
            
            animation.getTimeline().setOnFinished(event -> root.getChildren().removeAll(filter, content));

            animation.start();
        }
    }

    public static void load() {
        stage.setScene(scene);
        stage.setTitle(getTitle());
        stage.setWidth(getWidth());
        stage.setHeight(getHeight());
        stage.show();
    }

    public static void setTitle(String title) {
        FXComponentRouter.title.set(title);
    }

    public static String getTitle() {
        return title.get();
    }

    public static StringProperty titleProperty() {
        return title;
    }

    public static void setSize(double width, double height) {
        setWidth(width);
        setHeight(height);
    }

    public static void setWidth(double width) {
        FXComponentRouter.width.set(width);
    }

    public static double getWidth() {
        return width.get();
    }

    public static DoubleProperty widthProperty() {
        return width;
    }

    public static void setHeight(double height) {
        FXComponentRouter.height.set(height);
    }

    public static double getHeight() {
        return height.get();
    }

    public static DoubleProperty heightProperty() {
        return height;
    }

    public static Stage getStage() {
        return stage;
    }

    public static class CSSManager {
        private record Component(String path, boolean sync) { }

        private static final Map<String, String> loaded = new HashMap<>();
        private static final Map<String, Component> labelComponentMap = new HashMap<>();

        public static void add(String path) {
            add(path, false);
        }

        private static void add(String path, boolean sync) {
            final Pattern pattern = Pattern.compile("\\b(?<label>[\\w-]+)(.\\w+)?\\b");
            final List<Path> paths = new FXResourceLoader(application).load(path);

            paths.forEach(p -> {
                final Matcher matcher = pattern.matcher(p.getFileName().toString());

                if (matcher.matches()) {
                    labelComponentMap.put(matcher.group("label"), new Component(p.toUri().toString(), sync));

                    if (!sync)
                        loaded.put(matcher.group("label"), p.toUri().toString());
                }
            });
        }

        public static void load(String... labels) {
            Arrays.stream(labels).forEach(label -> loaded.putIfAbsent(label, labelComponentMap.get(label).path));
        }

        public static void load(Collection<String> labels) {
            labels.forEach(CSSManager::load);
        }

        public static void remove(String... labels) {
            Arrays.stream(labels).filter(label -> labelComponentMap.get(label).sync).forEach(loaded::remove);
        }

        public static void remove(Collection<String> labels) {
            labels.forEach(CSSManager::remove);
        }

        public static Collection<String> get() {
            return loaded.values();
        }
    }
}
