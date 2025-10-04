package com.lld.examples.observer;

import lombok.extern.slf4j.Slf4j;

/**
 * Concrete observer implementation for TV Channel
 */
@Slf4j
public class TVChannel implements NewsObserver {
    private final String channelName;
    
    public TVChannel(String channelName) {
        this.channelName = channelName;
    }
    
    @Override
    public void update(String news) {
        log.info("TV Channel '{}' broadcasting: {}", channelName, news);
    }
    
    @Override
    public String getName() {
        return "TV Channel: " + channelName;
    }
}
