package com.unimanager.observer;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventManager {
    private Map<String, List<EventListener>> listeners = new HashMap<>();

    public EventManager(String... operations) {
        for (String operation : operations) {
            listeners.put(operation, new CopyOnWriteArrayList<>());
        }
    }

    public void subscribe(String eventType, EventListener listener) {
        List<EventListener> users = listeners.get(eventType);
        if (users != null) {
            users.add(listener);
        } else {
            // Create new list if event type doesn't exist
            listeners.put(eventType, new CopyOnWriteArrayList<>(List.of(listener)));
        }
    }

    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> users = listeners.get(eventType);
        if (users != null) {
            users.remove(listener);
        }
    }

    public void notify(String eventType, String data) {
        List<EventListener> users = listeners.get(eventType);
        if (users != null) {
            for (EventListener listener : users) {
                listener.update(eventType, data);
            }
        }
    }

    public boolean hasSubscribers(String eventType) {
        List<EventListener> users = listeners.get(eventType);
        return users != null && !users.isEmpty();
    }

    public int getSubscriberCount(String eventType) {
        List<EventListener> users = listeners.get(eventType);
        return users != null ? users.size() : 0;
    }
}
