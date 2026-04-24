/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.Resources;

/**
 *
 * @author Ash
 */
public class Sensor implements BaseModel{
    private String id;
    private String type;
    private String status;
    private double currentValue;
    private String roomid;

    public Sensor(String id, String type, String status, double currentValue) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.currentValue = currentValue;
        this.roomid = "";
    }

    
    
    
    
    
    public Sensor(String id, String type, String status, double currentValue, String roomid) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.currentValue = currentValue;
        this.roomid = roomid;
        
        if(this.roomid == null)
        {this.roomid = "";
        }
        
    }
   
    
    public Sensor() {  
    }

  
    
    @Override
    public void setId(String id){
        this.id = id;
    }
    
    @Override
    public String getId(){
        return id;
    }

    public String getRoomid() {
        return roomid;
    }

    public void setRoomid(String roomid) {
        this.roomid = roomid;
    }
   
    
    
    

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
    }
    
  
    }
 
    
    
    
   
    
    
    
    
    
    
    
    
    
    
    
