package com.lld.examples.observer;

import lombok.extern.slf4j.Slf4j;

/**
 * Concrete observer implementation for Online News Portal
 */
@Slf4j
public class OnlineNewsPortal implements NewsObserver {
    private final String portalName;
    
    public OnlineNewsPortal(String portalName) {
        this.portalName = portalName;
    }
    
    @Override
    public void update(String news) {
        log.info("Online Portal '{}' publishing: {}", portalName, news);
    }
    
    @Override
    public String getName() {
        return "Online Portal: " + portalName;
    }
}
