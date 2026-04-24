/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.Resources;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Ash
 */
public class Room implements BaseModel{
    private String roomid;
    private String name;
    private int capacity;
    private List <String> sensorIds = new ArrayList<>();

    public Room() {
    }

    
    
    public Room(String id, String name, int capacity) {
        this.roomid = id;
        this.name = name;
        this.capacity = capacity;
    }
    
    
    
    public Room(String id, String name, int capacity,String sensors) {
        this.roomid = id;
        this.name = name;
        this.capacity = capacity;
        String data = sensors;
        sensorIds.add(data);
    }
    
    
        
    
    
    
    public List<String> getSensorIds() {
        return sensorIds;
    }

    public void setSensorIds(List<String> sensorIds) {
        this.sensorIds = sensorIds;
    }
    
    
 
    
    
    
    @Override
    public String getId() {
        return roomid;
    }
    
    
    @Override
    public void setId(String id) {
        this.roomid = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    
       
    
    
    
    
}
