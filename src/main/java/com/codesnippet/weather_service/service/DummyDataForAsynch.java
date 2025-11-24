package com.codesnippet.weather_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DummyDataForAsynch {

    private static final Logger log = LoggerFactory.getLogger ( DummyDataForAsynch.class );

    @Async
    public void getData(){
       var listOfData =  List.of ("Mahesh", "Edwin", "Cruz");
       log.info ( "Current thread is : " + Thread.currentThread().getName() );
       listOfData.forEach ( System.out::println );
    }
}
