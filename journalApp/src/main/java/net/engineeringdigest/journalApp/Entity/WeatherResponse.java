package net.engineeringdigest.journalApp.Entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
@Getter
@Setter
@Document
public class WeatherResponse {
private Current current;
    @Getter
    @Setter
    public class Current{
        public String observation_time;
        public int temperature;
        public ArrayList<String> weather_descriptions;
        public int feelslike;

    }

}
