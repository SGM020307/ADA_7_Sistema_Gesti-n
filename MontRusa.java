/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */

public class MontRusa extends Atracciones {
    private final double velocidadMaxima;
    private final double longitudVia;

    public MontRusa(String nombre, int capacidad, double velocidad, double longitud) {
        super(nombre, capacidad);
        this.velocidadMaxima = velocidad;
        this.longitudVia = longitud;
    }

    @Override
    public void arrancar() {
        System.out.println("Iniciando " + nombre + ": Encendiendo motores de cadena y verificando frenos magneticos.");
        this.abierta = true;
    }

    @Override
    public int IndiceDeRiesgo() {return 80;}

    @Override
    public String ReporteDeSeguridad() {return "Frenos magneticos inspeccionados.";}
}