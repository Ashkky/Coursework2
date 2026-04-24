/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.dao;
import com.packages.Resources.*;
import java.util.*;

/**
 *
 * @author Ash
 */
public class Database {
    public static final List<Room> ROOM = new ArrayList<>();
    public static final List<Sensor> SENSORS = new ArrayList<>(); 
    public static final List<SensorReading> READINGS = new ArrayList<>();
    
    
    
    static{
    
        ROOM.add(new Room("LIB-100","Library",150 ));
        ROOM.add(new Room("GYM-102","GYM",50,"C02-002"));
        ROOM.add(new Room("Dorm-212","Dormroom",6,"TEMP-001"));
        ROOM.add(new Room("OFF-324","Office",6));
        
        
        
        SENSORS.add(new Sensor("TEMP-001","TEMP","Active",30,"LIB-100"));
        SENSORS.add(new Sensor("C02-002","C02","Maintenance",40,"GYM-102"));
        SENSORS.add(new Sensor("Smo-008","SMOKE","Offline",40));
        
        READINGS.add(new SensorReading("000", 1300 ,40.0));
        READINGS.add(new SensorReading("001", 1530 ,38.5));
        READINGS.add(new SensorReading("002", 1740 ,37.8));
        READINGS.add(new SensorReading("003", 1845 ,32.0));
        READINGS.add(new SensorReading("004", 2030 ,22.5));
        READINGS.add(new SensorReading("005", 2100 ,20.5));
                
        
    
    
    
    }
    
}
