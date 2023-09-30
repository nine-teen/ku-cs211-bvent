package cs211.project.services;

import java.time.format.DateTimeFormatter;

import java.util.Arrays;
import java.util.function.Function;

public class FXUtils {
    public enum TextFormat { SNAKE_CASE, LOWER_CAMEL_CASE, UPPER_CAMEL_CASE, KEBAB_CASE, SCREAMING_SNAKE_CASE }


    //use this format
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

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

    public static DateTimeFormatter getDateTimeFormatter() {
        return dateTimeFormatter;
    }
}
