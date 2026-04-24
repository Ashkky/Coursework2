/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.rest;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.*;
import com.packages.Resources.Detailsclass;

/**
 *
 * @author Ash
 */

@Path("/Landingpage")






public class Details  {

    private static List<Detailsclass> info = new ArrayList<>();
    
     static{
    info.add(new Detailsclass("Version 1.0"));
    info.add(new Detailsclass("Made by w2091820"));
    info.add(new Detailsclass("Rooms --> /api/v1/rooms"));
    info.add(new Detailsclass("Sensors --> /api/v1/sensors"));
    
    }
   @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Detailsclass> getUserr(){
        return info;
    }
    
  
     
}
