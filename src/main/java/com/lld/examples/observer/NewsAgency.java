package com.lld.examples.observer;

import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern implementation for News Agency
 * NewsAgency acts as the Subject that notifies observers about news updates
 */
@Slf4j
public class NewsAgency {
    
    private final List<NewsObserver> observers = new ArrayList<>();
    private String latestNews;
    
    /**
     * Adds an observer to the list
     * 
     * @param observer the observer to add
     */
    public void addObserver(NewsObserver observer) {
        observers.add(observer);
        log.info("Added observer: {}", observer.getName());
    }
    
    /**
     * Removes an observer from the list
     * 
     * @param observer the observer to remove
     */
    public void removeObserver(NewsObserver observer) {
        observers.remove(observer);
        log.info("Removed observer: {}", observer.getName());
    }
    
    /**
     * Notifies all observers about the latest news
     */
    private void notifyObservers() {
        log.info("Notifying {} observers about news update", observers.size());
        for (NewsObserver observer : observers) {
            observer.update(latestNews);
        }
    }
    
    /**
     * Sets the latest news and notifies all observers
     * 
     * @param news the latest news
     */
    public void setNews(String news) {
        this.latestNews = news;
        log.info("News updated: {}", news);
        notifyObservers();
    }
    
    /**
     * Gets the latest news
     * 
     * @return the latest news
     */
    public String getLatestNews() {
        return latestNews;
    }
    
    /**
     * Gets the number of observers
     * 
     * @return number of observers
     */
    public int getObserverCount() {
        return observers.size();
    }
}

/**
 * Observer interface for news updates
 */
interface NewsObserver {
    void update(String news);
    String getName();
}

