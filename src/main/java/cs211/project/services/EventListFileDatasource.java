package cs211.project.services;

import org.apache.commons.io.FileUtils;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import cs211.project.models.EventList;
import cs211.project.models.Event;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

public class EventListFileDatasource implements Datasource<EventList> {
    private String directoryName;
    private String fileName;
    private DateTimeFormatter formatter = FXUtils.getDateTimeFormatter();
    public EventListFileDatasource(String directoryName, String fileName) {
        this.directoryName = directoryName;
        this.fileName = fileName;
        checkFileIsExisted();
    }
    private void checkFileIsExisted() {
        try {
            FileUtils.forceMkdir(new File(directoryName));
            String filePath = directoryName + File.separator + fileName;
            File file = new File(filePath);
            FileUtils.touch(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EventList readData() {
        EventList eventList = new EventList();
        String filePath = directoryName + File.separator + fileName;

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] line;
            while ((line = reader.readNext()) != null) {
                if (line.length == 0) continue;

                String eventId = line[0].trim();
                String organnizerName = line[1].trim();
                String eventName = line[2].trim();
                String eventDescription = line[3].trim();
                String eventLocation = line[4].trim();
                String eventStart = line[5].trim();
                String eventEnd = line[6].trim();
                int maxmembers = Integer.parseInt(line[7].trim());

                LocalDateTime startDateTime = LocalDateTime.parse(eventStart, formatter);
                LocalDateTime endDateTime = LocalDateTime.parse(eventEnd, formatter);
                eventList.addEvent(eventId, organnizerName, eventName, eventDescription, eventLocation, startDateTime, endDateTime, maxmembers);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return eventList;
    }

    @Override
    public void writeData(EventList data) {
        String filePath = directoryName + File.separator + fileName;

        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            for (Event event : data.getEvents()) {
                String[] line = {
                        event.getId(),
                        event.getOrganizerName(),
                        event.getName(),
                        event.getDescription(),
                        event.getLocation(),
                        event.getStart().format(formatter),
                        event.getEnd().format(formatter),
                        String.valueOf(event.getMaxMember())
                };
                writer.writeNext(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}