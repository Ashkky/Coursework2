/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.packages.exception;

/**
 *
 * @author Ash
 */
public class OrphanedSensors extends RuntimeException {
    public OrphanedSensors(String message) {
        super(message);
    }
}
