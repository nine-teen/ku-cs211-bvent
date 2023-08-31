package cs211.project.services;

import java.util.TreeMap;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class FXAnimation {
    private final TreeMap<Duration, KeyFrame> map = new TreeMap<>();
    private final Timeline timeline = new Timeline();

    public FXAnimation() { }

    public void addKeyFrame(KeyFrame keyFrame) {
        map.put(keyFrame.getTime(), keyFrame);
    }

    public void addKeyFrame(KeyFrame... keyFrames) {
        for (KeyFrame keyFrame : keyFrames)
            addKeyFrame(keyFrame);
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
