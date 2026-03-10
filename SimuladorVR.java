/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public class SimuladorVR extends Atracciones{
    private final String VersionSoftware;
    
    public SimuladorVR(String nombre, int capacidad, String Version) {
        super(nombre, capacidad);
        this.VersionSoftware = Version;
    }

    @Override
    public void arrancar() {
        System.out.println("Iniciando " + nombre + ": Encendiendo cascos VR y reiniciando las computadoras.");
        this.abierta = true;
    }

    @Override
    public int IndiceDeRiesgo() {return 40;}

    @Override
    public String ReporteDeSeguridad() {return "Instalaciones inspecionadas";}
}