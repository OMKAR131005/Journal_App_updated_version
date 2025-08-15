package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.Cache.AppCache;
import net.engineeringdigest.journalApp.Entity.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
@Component
public class WeatherService {
@Value("${api.key.value}")
    private String key;
    //private static String API="https://api.weatherstack.com/current?access_key=API_KEY&query=CITY";
    @Bean
    public  RestTemplate getrestTemplate(){
        return new RestTemplate();
    }
@Autowired
private AppCache appcache;
public  WeatherResponse getWeather(String city){
      String apiFinal = appcache.appCache.get("weather_api").replace("<CITY>",city);
      apiFinal = apiFinal.replace("<API_KEY>",key);
       ResponseEntity<WeatherResponse>weatherResponseResponseEntity=getrestTemplate().exchange(apiFinal, HttpMethod.GET,null, WeatherResponse.class);
       return  weatherResponseResponseEntity.getBody();
    }
}
