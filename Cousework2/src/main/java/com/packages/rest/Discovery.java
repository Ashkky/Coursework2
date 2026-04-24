/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.rest;

import com.packages.Resources.*;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.*;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import org.json.JSONObject;
/**
 *
 * @author Ash
 */
@ApplicationPath("/api/v1")
public class Discovery  extends Application{
    

    
    public Discovery(){
    }
 
    
    
    
    
      @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.add(Details.class);
        classes.add(SensorRoom.class);
        classes.add(SensorResource.class);
        return classes;
        
        
        
        
        
        
    




}

}
