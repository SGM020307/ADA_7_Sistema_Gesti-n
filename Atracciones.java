/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */

public abstract class Atracciones implements Auditables {
    protected String nombre;
    protected int capacidadMaxima;
    protected boolean abierta;

    public Atracciones(String nombre, int capacidadMaxima) {
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.abierta = false;
    }

    public abstract void arrancar();
}
