/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.rest;
import com.packages.dao.Database;
import com.packages.dao.GenericDAO;
import com.packages.Resources.Room;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import com.packages.exception.DataNotFoundException;
import com.packages.exception.OrphanedSensors;

/**
 *
 * @author Ash
 */
@Path("rooms")
public class SensorRoom {
    
    
    private GenericDAO<Room> RoomDAO = new GenericDAO<>(Database.ROOM);
    
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List <Room> geteveryroom(){
    return RoomDAO.getAll();
    }
    
    
    @GET
    @Path("/{Roomid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Room GetroombyID (@PathParam("Roomid") String roomid){
    Room room = RoomDAO.getById(roomid);
    if (room == null){
        throw new DataNotFoundException("Room that goes by " + roomid + " not found");
    }
    return room;
    }
    
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addroom(Room newroom){
    RoomDAO.add(newroom);
    }
    
    
    
    @DELETE
    @Path("/{Roomid}")
    public void deleteroom(@PathParam("Roomid") String Roomid){
    Room existingroom = RoomDAO.getById(Roomid);
    if (existingroom == null) {
        throw new DataNotFoundException("Room that goes by " + Roomid + " not found");
    }
   if (existingroom.getSensorIds().isEmpty()){
    RoomDAO.delete(Roomid);}
   else
    {throw new OrphanedSensors("Whoa you Can't delete this till you unlink your sensors");}
    
    }
}
    

