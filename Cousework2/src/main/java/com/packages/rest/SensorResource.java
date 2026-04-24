/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.rest;

import com.packages.dao.Database;
import com.packages.dao.GenericDAO;
import com.packages.Resources.Sensor;
import com.packages.Resources.SensorReading;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import com.packages.exception.DataNotFoundException;
import com.packages.exception.OrphanedSensors;
import com.packages.exception.DataException;
import java.util.ArrayList;
import java.util.Random;
import javax.ws.rs.core.Response;
/**
 *
 * @author Ash
 */
@Path("sensors")
public class SensorResource {
    
    
 Random gen = new Random();



    private GenericDAO<Sensor> SensorsDAO = new GenericDAO<>(Database.SENSORS);
    private GenericDAO<SensorReading> ReadingsDAO = new GenericDAO<>(Database.READINGS);
    
    
    
   
    
    
    
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> geteverysensor(@QueryParam("type") String type) {
        List<Sensor> all = SensorsDAO.getAll();
        List<Sensor> output = new ArrayList<>();

        if (type != null) {
            for (Sensor v : all) {
               if(v.getType().equals(type))
                    output.add(v);
                }
                return output;

            }
         else {
            output = SensorsDAO.getAll();
        }

        return output ;
    }

    @GET
    @Path("/{Sensorid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Sensor GetsensorbyID(@PathParam("Sensorid") String sensorid
    ) {
        Sensor thesensor = SensorsDAO.getById(sensorid);
        if (thesensor == null) {
            throw new DataNotFoundException("Sensor  " + sensorid + " can not found");
        }
        return thesensor;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addsensor(Sensor newroom
    ) {
        Sensor check = SensorsDAO.getById(newroom.getId());
        if (check == null)
             {SensorsDAO.add(newroom);}
        else{
        throw new DataException("The sensor id " + newroom.getId() + "is already in use change the name");
        }
        
        
    }

    @DELETE
    @Path("/{Sensorid}")
    public void deletesensor(@PathParam("Sensorid") String Sensorid
    ) {
        Sensor existingsensor = SensorsDAO.getById(Sensorid);
        if (existingsensor == null) {
            throw new DataNotFoundException("Sensor " + Sensorid + " not found");
        }
        if (existingsensor.getRoomid().isEmpty()) {
            SensorsDAO.delete(Sensorid);
            Response.accepted();
        }
        else {
        throw new OrphanedSensors("Unlink the sensor from this room before you proceed");
        }
    
    
    }
         
     @GET
     @Path("/{Sensorid}/read")
     @Produces(MediaType.APPLICATION_JSON)
    public SensorReading SensorReadingResource(@PathParam("Sensorid") String Sensorid) {
        Sensor sensor = SensorsDAO.getById(Sensorid);
        if (sensor == null) {
            throw new DataNotFoundException("Sensor " + Sensorid + " not found.");
        }
        int randomnum =  gen.nextInt(0, 5);
        String readingId = "00" + String.valueOf(randomnum); 
        SensorReading selectedreading = ReadingsDAO.getById(readingId);

        if (selectedreading != null) {
            return selectedreading;
        }
        
        throw new DataNotFoundException("Reading  " + readingId + " not found.");
    
    
    
    }
        
    
   
   

    }
    
    






