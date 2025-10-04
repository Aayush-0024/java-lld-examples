package com.lld.examples.observer;

import lombok.extern.slf4j.Slf4j;

/**
 * Concrete observer implementation for Radio Station
 */
@Slf4j
public class RadioStation implements NewsObserver {
    private final String stationName;
    
    public RadioStation(String stationName) {
        this.stationName = stationName;
    }
    
    @Override
    public void update(String news) {
        log.info("Radio Station '{}' announcing: {}", stationName, news);
    }
    
    @Override
    public String getName() {
        return "Radio Station: " + stationName;
    }
}
