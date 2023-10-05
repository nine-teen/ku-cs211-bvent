package cs211.project.services;

import java.time.LocalDateTime;

public class FXLocalDateTimeInterval extends FXInterval<LocalDateTime> {
    public FXLocalDateTimeInterval(LocalDateTime start, LocalDateTime end) {
        super(start, end);
    }
}
