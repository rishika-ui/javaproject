module com.unimanager {
    requires java.logging;
    requires java.sql;
    
    exports com.unimanager;
    exports com.unimanager.entity;
    exports com.unimanager.enums;
    exports com.unimanager.service;
    exports com.unimanager.repository;
    exports com.unimanager.exception;
    exports com.unimanager.strategy;
    exports com.unimanager.observer;
    exports com.unimanager.factory;
    exports com.unimanager.util;
    exports com.unimanager.config;
    
    opens com.unimanager to java.logging;
}