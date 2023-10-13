package cs211.project.services;

import java.nio.file.Path;
import java.time.LocalDateTime;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;

import cs211.project.models.*;
import javafx.scene.image.Image;
import javafx.util.StringConverter;

import cs211.project.cs211661project.Role;

public class FXUtils {
    public enum TextFormat { SNAKE_CASE, LOWER_CAMEL_CASE, UPPER_CAMEL_CASE, KEBAB_CASE, SCREAMING_SNAKE_CASE }

    private static final DateTimeFormatter DEFAULT_DATE_TIME_FORMATTER = new DateTimeFormatter();
    private static final ImagePath DEFAULT_IMAGE_PATH = new ImagePath();
    private static final DataSourcePath DEFAULT_DATA_SOURCE_PATH = new DataSourcePath();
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

    public static class DateTimeFormatter {
        private final java.time.format.DateTimeFormatter dateTimeFormatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        private DateTimeFormatter() { }

        public java.time.format.DateTimeFormatter getDateTimeFormatter() {
            return dateTimeFormatter;
        }
    }

    public static class ImagePath {
        private final String directory = "img/";
        private final String resource = "/cs211/project/assets/img/default/";

        private ImagePath() { }

        public String getUser() {
            return directory + "user/";
        }

        public String getEvent() {
            return directory + "event/";
        }

        public String getDefaultUser() {
            return resource + "profile.jpg";
        }

        public String getDefaultEvent() {
            return resource + "event.png";
        }

        public String getProfile() {
            return "/cs211/project/assets/img/";
        }
    }

    public static class DataSourcePath {
        private DataSourcePath() { }

        public String getUser() {
            return "data/user.csv";
        }

        public String getUserEvent() {
            return "data/user-event.csv";
        }

        public String getEvent() {
            return "data/event.csv";
        }

        public String getUserCoTeam() {
            return "data/user-co_team.csv";
        }

        public String getCoTeam() {
            return "data/co_team.csv";
        }

        public String getActivity() {
            return "data/activity.csv";
        }

        public String getMessage() {
            return "data/message.csv";
        }

        public String getUserBlackList() {
            return "data/user-black_list.csv";
        }
    }

    public static class CSVFieldConverter {
        private final StringConverter<String> stringStringConverter = new StringConverter<>() {
            @Override
            public String toString(String s) {
                return s.replaceAll("\n", "<endl>").replaceAll(",", "<comm>");
            }

            @Override
            public String fromString(String s) {
                return s.replaceAll("<endl>", "\n").replaceAll("<comm>", ",");
            }
        };

        private final StringConverter<Number> numberStringConverter = new StringConverter<>() {
            @Override
            public String toString(Number number) {
                return number.toString();
            }

            @Override
            public Number fromString(String s) {
                return new Number() {
                    @Override
                    public int intValue() {
                        return (int) Double.parseDouble(s);
                    }

                    @Override
                    public long longValue() {
                        return (long) Double.parseDouble(s);
                    }

                    @Override
                    public float floatValue() {
                        return (float) Double.parseDouble(s);
                    }

                    @Override
                    public double doubleValue() {
                        return Double.parseDouble(s);
                    }
                };
            }
        };

        private final StringConverter<Boolean> booleanStringConverter = new StringConverter<Boolean>() {
            @Override
            public String toString(Boolean aBoolean) {
                return aBoolean.toString();
            }

            @Override
            public Boolean fromString(String s) {
                return Boolean.parseBoolean(s);
            }
        };

        private final StringConverter<LocalDateTime> localDateTimeStringConverter = new StringConverter<>() {
            @Override
            public String toString(LocalDateTime localDateTime) {
                return localDateTime.format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());
            }

            @Override
            public LocalDateTime fromString(String s) {
                return LocalDateTime.parse(s, FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());
            }
        };

        private final StringConverter<LocalDateTime> defaultFormatLocalDateTimeStringConverter = new StringConverter<LocalDateTime>() {
            @Override
            public String toString(LocalDateTime localDateTime) {
                return localDateTime.toString();
            }

            @Override
            public LocalDateTime fromString(String s) {
                return LocalDateTime.parse(s);
            }
        };

        private final StringConverter<Interval<LocalDateTime>> localDateTimeIntervalStringConverter = new StringConverter<>() {
            @Override
            public String toString(Interval<LocalDateTime> timeInterval) {
                return FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(timeInterval.getStart()) + "->" + FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(timeInterval.getEnd());
            }

            @Override
            public Interval<LocalDateTime> fromString(String s) {
                String[] values = s.split("->");

                if (values.length != 2)
                    return null;

                return new Interval<>(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().fromString(values[0]), FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().fromString(values[1]));
            }
        };

        private final StringConverter<Role> roleStringConverter = new StringConverter<>() {
            @Override
            public String toString(Role role) {
                return role.getLabel();
            }

            @Override
            public Role fromString(String s) {
                return Role.roleOf(s);
            }
        };

        private CSVFieldConverter() { }

        public StringConverter<String> getStringStringConverter() {
            return stringStringConverter;
        }

        public StringConverter<Number> getNumberStringConverter() {
            return numberStringConverter;
        }

        public StringConverter<Boolean> getBooleanStringConverter() {
            return booleanStringConverter;
        }

        public StringConverter<LocalDateTime> getLocalDateTimeStringConverter() {
            return localDateTimeStringConverter;
        }

        public StringConverter<LocalDateTime> getDefaultFormatLocalDateTimeStringConverter() {
            return defaultFormatLocalDateTimeStringConverter;
        }

        public StringConverter<Interval<LocalDateTime>> getLocalDateTimeIntervalStringConverter() {
            return localDateTimeIntervalStringConverter;
        }

        public StringConverter<Role> getRoleStringConverter() {
            return roleStringConverter;
        }
    }

    public static class ModelCSVField {
        private final Collection<CSVField<User, ?>> userCSVFields = new ArrayList<>();
        private final Collection<CSVField<UserEvent, ?>> userEventCSVFields = new ArrayList<>();
        private final Collection<CSVField<Event, ?>> eventCSVFields = new ArrayList<>();
        private final Collection<CSVField<UserCoTeam, ?>> userCoTeamCSVFields = new ArrayList<>();
        private final Collection<CSVField<CoTeam, ?>> coTeamCSVFields = new ArrayList<>();
        private final Collection<CSVField<Message, ?>> messageCSVFields = new ArrayList<>();
        private final Collection<CSVField<Activity, ?>> activityCSVFields = new ArrayList<>();
        private final Collection<CSVField<UserBlackList, ?>> userBlackListCSVFields = new ArrayList<>();

        {
            userCSVFields.add(new CSVField<User, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().usernameProperty());
                }
            });
            userCSVFields.add(new CSVField<User, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().passwordProperty());
                }
            });
            userCSVFields.add(new CSVField<User, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().firstNameProperty());
                }
            });
            userCSVFields.add(new CSVField<User, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().lastNameProperty());
                }
            });
            userCSVFields.add(new CSVField<User, Role>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getRoleStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().roleProperty());
                }
            });
            userCSVFields.add(new CSVField<User, LocalDateTime>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter());
                    setValueFactory(userStringValueDataFeatures -> userStringValueDataFeatures.model().lastLogonProperty());
                }
            });

            userEventCSVFields.add(new CSVField<UserEvent, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userEventStringValueDataFeatures -> userEventStringValueDataFeatures.model().getId().usernameProperty());
                }
            });
            userEventCSVFields.add(new CSVField<UserEvent, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userEventStringValueDataFeatures -> userEventStringValueDataFeatures.model().getId().eventIdProperty());
                }
            });

            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().idProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().usernameProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().nameProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().descriptionProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(eventStringValueDataFeatures -> eventStringValueDataFeatures.model().locationProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, Number>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getNumberStringConverter());
                    setValueFactory(eventNumberValueDataFeatures -> eventNumberValueDataFeatures.model().maxMemberProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, Boolean>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getBooleanStringConverter());
                    setValueFactory(eventBooleanValueDataFeatures -> eventBooleanValueDataFeatures.model().cancelledProperty());
                }
            });
            eventCSVFields.add(new CSVField<Event, Interval<LocalDateTime>>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeIntervalStringConverter());
                    setValueFactory(eventIntervalValueDataFeatures -> eventIntervalValueDataFeatures.model().timeProperty());
                }
            });

            userCoTeamCSVFields.add(new CSVField<UserCoTeam, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userCoTeamStringValueDataFeatures -> userCoTeamStringValueDataFeatures.model().getId().usernameProperty());
                }
            });
            userCoTeamCSVFields.add(new CSVField<UserCoTeam, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userCoTeamStringValueDataFeatures -> userCoTeamStringValueDataFeatures.model().getId().coTeamIdProperty());
                }
            });

            coTeamCSVFields.add(new CSVField<CoTeam, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(coTeamStringValueDataFeatures -> coTeamStringValueDataFeatures.model().idProperty());
                }
            });
            coTeamCSVFields.add(new CSVField<CoTeam, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(coTeamStringValueDataFeatures -> coTeamStringValueDataFeatures.model().eventIdProperty());
                }
            });
            coTeamCSVFields.add(new CSVField<CoTeam, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(coTeamStringValueDataFeatures -> coTeamStringValueDataFeatures.model().nameProperty());
                }
            });
            coTeamCSVFields.add(new CSVField<CoTeam, Number>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getNumberStringConverter());
                    setValueFactory(coTeamStringValueDataFeatures -> coTeamStringValueDataFeatures.model().maxMemberProperty());
                }
            });
            coTeamCSVFields.add(new CSVField<CoTeam, Interval<LocalDateTime>>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeIntervalStringConverter());
                    setValueFactory(coTeamStringValueDataFeatures -> coTeamStringValueDataFeatures.model().timeProperty());
                }
            });

            activityCSVFields.add(new CSVField<Activity, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(activityStringValueDataFeatures -> activityStringValueDataFeatures.model().idProperty());
                }
            });
            activityCSVFields.add(new CSVField<Activity, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(activityStringValueDataFeatures -> activityStringValueDataFeatures.model().parentIdProperty());
                }
            });
            activityCSVFields.add(new CSVField<Activity, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(activityStringValueDataFeatures -> activityStringValueDataFeatures.model().nameProperty());
                }
            });
            activityCSVFields.add(new CSVField<Activity, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(activityStringValueDataFeatures -> activityStringValueDataFeatures.model().descriptionProperty());
                }
            });
            activityCSVFields.add(new CSVField<Activity, Interval<LocalDateTime>>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeIntervalStringConverter());
                    setValueFactory(activityStringValueDataFeatures -> activityStringValueDataFeatures.model().timeProperty());
                }
            });

            messageCSVFields.add(new CSVField<Message, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(messageStringValueDataFeatures -> messageStringValueDataFeatures.model().getId().senderProperty());
                }
            });
            messageCSVFields.add(new CSVField<Message, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(messageStringValueDataFeatures -> messageStringValueDataFeatures.model().getId().coTeamIdProperty());
                }
            });
            messageCSVFields.add(new CSVField<Message, LocalDateTime>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getDefaultFormatLocalDateTimeStringConverter());
                    setValueFactory(messageStringValueDataFeatures -> messageStringValueDataFeatures.model().getId().timeStampProperty());
                }
            });
            messageCSVFields.add(new CSVField<Message, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(messageStringValueDataFeatures -> messageStringValueDataFeatures.model().textProperty());
                }
            });

            userBlackListCSVFields.add(new CSVField<UserBlackList, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userBlackListStringValueDataFeatures -> userBlackListStringValueDataFeatures.model().getId().usernameProperty());
                }
            });
            userBlackListCSVFields.add(new CSVField<UserBlackList, String>() {
                {
                    setConverter(FXUtils.getDefaultCsvFieldConverter().getStringStringConverter());
                    setValueFactory(userBlackListStringValueDataFeatures -> userBlackListStringValueDataFeatures.model().getId().refIdProperty());
                }
            });
        }

        private ModelCSVField() { }

        public Collection<CSVField<User, ?>> getUserCSVFields() {
            return Collections.unmodifiableCollection(userCSVFields);
        }

        public Collection<CSVField<UserEvent, ?>> getUserEventCSVFields() {
            return userEventCSVFields;
        }

        public Collection<CSVField<Event, ?>> getEventCSVFields() {
            return Collections.unmodifiableCollection(eventCSVFields);
        }

        public Collection<CSVField<UserCoTeam, ?>> getUserCoTeamCSVFields() {
            return userCoTeamCSVFields;
        }

        public Collection<CSVField<CoTeam, ?>> getCoTeamCSVFields() {
            return coTeamCSVFields;
        }

        public Collection<CSVField<Activity, ?>> getActivityCSVFields() {
            return activityCSVFields;
        }

        public Collection<CSVField<Message, ?>> getMessageCSVFields() {
            return messageCSVFields;
        }

        public Collection<CSVField<UserBlackList, ?>> getUserBlackListCSVFields() {
            return userBlackListCSVFields;
        }
    }

    public static DateTimeFormatter getDefaultDateTimeFormatter() {
        return DEFAULT_DATE_TIME_FORMATTER;
    }

    public static ImagePath getDefaultImagePath() {
        return DEFAULT_IMAGE_PATH;
    }

    public static DataSourcePath getDefaultDataSourcePath() {
        return DEFAULT_DATA_SOURCE_PATH;
    }

    public static CSVFieldConverter getDefaultCsvFieldConverter() {
        return DEFAULT_CSV_FIELD_CONVERTER;
    }

    public static ModelCSVField getDefaultModelCsvField() {
        return DEFAULT_MODEL_CSV_FIELD;
    }
}
