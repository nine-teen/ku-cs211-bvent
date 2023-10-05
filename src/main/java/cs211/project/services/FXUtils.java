package cs211.project.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;

import javafx.util.StringConverter;

import cs211.project.models.Event;

public class FXUtils {
    public enum TextFormat { SNAKE_CASE, LOWER_CAMEL_CASE, UPPER_CAMEL_CASE, KEBAB_CASE, SCREAMING_SNAKE_CASE }

    private static final CSVFieldConverter DEFAULT_CSV_FIELD_CONVERTER = new CSVFieldConverter();
    private static final ModelCSVField DEFAULT_MODEL_CSV_FIELD = new ModelCSVField();

    public static String textNormalize(String text, StringTokenizer tokenizer, TextFormat format) {
        final String[] tokens = tokenizer.apply(text);

        String delimiter = "";
        Function<String, String> mapper = null;

        switch (format) {
            case SNAKE_CASE -> {
                delimiter = "_";
                mapper = String::toLowerCase;
            }
            case LOWER_CAMEL_CASE, UPPER_CAMEL_CASE -> mapper = token -> Character.toUpperCase(token.charAt(0)) + token.substring(1).toLowerCase();
            case KEBAB_CASE -> {
                delimiter = "-";
                mapper = String::toLowerCase;
            }
            case SCREAMING_SNAKE_CASE -> {
                delimiter = "_";
                mapper = String::toUpperCase;
            }
        }

        StringBuilder builder = new StringBuilder(String.join(delimiter, Arrays.stream(tokens).map(mapper).toList()));

        if (format == TextFormat.LOWER_CAMEL_CASE)
            builder.setCharAt(0, Character.toLowerCase(builder.charAt(0)));

        return builder.toString();
    }

    public static DateTimeFormatter dateTimeFormatter() {
        return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    }

    public static class CSVFieldConverter {
        private final StringConverter<FXLocalDateTimeInterval> fxLocalDateTimeIntervalStringConverter = new StringConverter<>() {
            @Override
            public String toString(FXLocalDateTimeInterval timeInterval) {
                return timeInterval.getStart().toString() + "-" + timeInterval.getEnd().toString();
            }

            @Override
            public FXLocalDateTimeInterval fromString(String s) {
                String[] values = s.split("-");

                if (values.length != 2)
                    return null;

                return new FXLocalDateTimeInterval(LocalDateTime.parse(values[0]), LocalDateTime.parse(values[1]));
            }
        };

        private CSVFieldConverter() { }

        public StringConverter<FXLocalDateTimeInterval> getFxLocalDateTimeIntervalStringConverter() {
            return fxLocalDateTimeIntervalStringConverter;
        }
    }

    public static class ModelCSVField {
        private final Collection<CSVField<Event, ?>> eventCSVFields = new ArrayList<>();

        {
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().idProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().nameProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().descriptionProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().locationProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, Number>() {
                {
                    setValueFactory(eventNumberValueDataFeatures -> eventNumberValueDataFeatures.model().maxMemberProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, FXLocalDateTimeInterval>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getFxLocalDateTimeIntervalStringConverter());
                    setValueFactory(eventFXLocalDateTimeIntervalValueDataFeatures -> eventFXLocalDateTimeIntervalValueDataFeatures.model().registrationTimeProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, FXLocalDateTimeInterval>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getFxLocalDateTimeIntervalStringConverter());
                    setValueFactory(eventFXLocalDateTimeIntervalValueDataFeatures -> eventFXLocalDateTimeIntervalValueDataFeatures.model().eventTimeProperty());
                }
            });
        }

        private ModelCSVField() { }

        public Collection<CSVField<Event, ?>> getEventCSVFields() {
            return Collections.unmodifiableCollection(eventCSVFields);
        }
    }

    public static CSVFieldConverter getDefaultCsvFieldConverter() {
        return DEFAULT_CSV_FIELD_CONVERTER;
    }

    public static ModelCSVField getDefaultModelCsvField() {
        return DEFAULT_MODEL_CSV_FIELD;
    }
}
