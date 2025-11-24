package com.codesnippet.weather_service.service;

import com.codesnippet.weather_service.entity.Weather;
import com.codesnippet.weather_service.repository.WeatherRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    private static final Logger log = LoggerFactory.getLogger ( WeatherService.class );
    private final WeatherRepository weatherRepository;
    private final DummyDataForAsynch dummyClass;

    public WeatherService(WeatherRepository weatherRepository, DummyDataForAsynch dummyClass) {
        this.weatherRepository = weatherRepository;
        this.dummyClass = dummyClass;
    }

    @Cacheable(value = "weather", key = "#city")
    public String getWeatherByCity(String city) {
        System.out.println("Fetching data from DB for city: " + city);
        Optional<Weather> weather = weatherRepository.findByCity(city);
        log.info ( "Current thread is for getWeatherByCity : " + Thread.currentThread ().getName () );

        dummyClass.getData ();
        return weather.map(data -> data.getForecast ())
                .orElse("Weather data not available");
    }
    @Async
    public void getData(){
       var listOfData =  List.of ("Mahesh", "Edwin", "Cruz");
       log.info ( "Current thread for Async : " + Thread.currentThread ().getName () );
        System.out.println ("List of data is : " + listOfData);
    }

    @CachePut(value = "weather",key = "#city")
    public String updateWeather(String city, String updatedWeather) {
        weatherRepository.findByCity(city).ifPresent(weather -> {
            weather.setForecast(updatedWeather);
            weatherRepository.save(weather);
        });
        return updatedWeather;
    }
    @Transactional
    @CacheEvict(value = "weather",key = "#city")
    public void deleteWeather(String city) {
        System.out.println("Removing weather data for city: " + city);
        weatherRepository.deleteByCity(city);
    }
}
