package cs211.project.services;

import java.util.Arrays;
import java.util.TreeMap;

import javafx.util.Duration;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

public class FXAnimation {
    private final TreeMap<Duration, KeyFrame> map = new TreeMap<>();

    private final Timeline timeline = new Timeline();

    public void add(KeyFrame... keyFrames) {
        Arrays.stream(keyFrames).forEach(keyFrame -> map.put(keyFrame.getTime(), keyFrame));
    }

    public void start() {
        start(1);
    }

    public void start(double rate) {
        timeline.getKeyFrames().addAll(map.values());
        timeline.setRate(rate);
        timeline.play();
    }

    public Timeline getTimeline() {
        return timeline;
    }
}
