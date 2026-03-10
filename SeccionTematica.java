/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
import java.util.ArrayList;

public class SeccionTematica {
    private final String nombreSeccion;
    private final ArrayList<Atracciones> atracciones;
    private final ArrayList<Trabajadores> personal;

    public SeccionTematica(String nombreSeccion) {
        this.nombreSeccion = nombreSeccion;
        this.atracciones = new ArrayList<>();
        this.personal = new ArrayList<>();
    }

    public void añadirAtraccion(Atracciones a) { atracciones.add(a); }
    public void contratarPersonal(Trabajadores t) { personal.add(t); }

    public void arrancarTodoElSector() {
        System.out.println("- Arrancando Sector: " + nombreSeccion + " -");
        for (Atracciones a : atracciones) {
            a.arrancar();
        }
    }
}