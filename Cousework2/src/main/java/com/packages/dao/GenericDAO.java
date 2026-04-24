/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.dao;
import com.packages.Resources.*;
import com.packages.dao.Database;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Ash
 */
public class GenericDAO <T extends BaseModel>{
    private final List<T> Stuff;
    
    
    public GenericDAO(List<T> Stuff){
    this.Stuff = Stuff;
    } 
    
    
    public List<T> getAll(){
    return Stuff;
    }
    
    
    
    public T getById (String id){
    for (T i : Stuff){
    if (i.getId().equals(id)) {return i; }
    }
        return null;
    
    }
      
    
 
    
    public void add (T item) {
            Stuff.add(item);
            // item.setId(i.toString()); 
            
        }
        
    
     
    
    
     public void update(T updateItem){
    for (int i = 0; i < Stuff.size(); i++ ){
        T item = Stuff.get(i);
        if (item.getId() == updateItem.getId()){
        Stuff.set(i, updateItem);
        return;
        }

    }


}

     
     
     
     
     
public void delete(String id) {
 
    Stuff.removeIf(item -> item.getId().equals(id));
    }
       }

/**
 
    * */






