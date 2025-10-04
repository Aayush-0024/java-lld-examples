package com.lld.examples.observer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for NewsAgency Observer Pattern
 */
class NewsAgencyTest {
    
    private NewsAgency newsAgency;
    private TVChannel tvChannel;
    private RadioStation radioStation;
    private OnlineNewsPortal onlinePortal;
    
    @BeforeEach
    void setUp() {
        newsAgency = new NewsAgency();
        tvChannel = new TVChannel("CNN");
        radioStation = new RadioStation("BBC Radio");
        onlinePortal = new OnlineNewsPortal("TechCrunch");
    }
    
    @Test
    void testAddObserver() {
        assertEquals(0, newsAgency.getObserverCount(), "Initially no observers");
        
        newsAgency.addObserver(tvChannel);
        assertEquals(1, newsAgency.getObserverCount(), "Should have 1 observer");
        
        newsAgency.addObserver(radioStation);
        assertEquals(2, newsAgency.getObserverCount(), "Should have 2 observers");
    }
    
    @Test
    void testRemoveObserver() {
        newsAgency.addObserver(tvChannel);
        newsAgency.addObserver(radioStation);
        assertEquals(2, newsAgency.getObserverCount(), "Should have 2 observers");
        
        newsAgency.removeObserver(tvChannel);
        assertEquals(1, newsAgency.getObserverCount(), "Should have 1 observer after removal");
    }
    
    @Test
    void testSetNewsNotifiesObservers() {
        newsAgency.addObserver(tvChannel);
        newsAgency.addObserver(radioStation);
        newsAgency.addObserver(onlinePortal);
        
        String testNews = "Breaking: New technology breakthrough announced";
        
        // This should not throw any exceptions
        assertDoesNotThrow(() -> newsAgency.setNews(testNews), 
                          "Setting news should not throw exception");
        
        assertEquals(testNews, newsAgency.getLatestNews(), "Latest news should be set");
    }
    
    @Test
    void testMultipleNewsUpdates() {
        newsAgency.addObserver(tvChannel);
        
        String news1 = "First news update";
        String news2 = "Second news update";
        
        newsAgency.setNews(news1);
        assertEquals(news1, newsAgency.getLatestNews(), "First news should be set");
        
        newsAgency.setNews(news2);
        assertEquals(news2, newsAgency.getLatestNews(), "Second news should override first");
    }
    
    @Test
    void testObserverNames() {
        assertEquals("TV Channel: CNN", tvChannel.getName(), "TV Channel name should be correct");
        assertEquals("Radio Station: BBC Radio", radioStation.getName(), "Radio Station name should be correct");
        assertEquals("Online Portal: TechCrunch", onlinePortal.getName(), "Online Portal name should be correct");
    }
}
