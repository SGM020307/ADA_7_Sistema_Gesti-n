/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public class CarritosDeGolf implements Auditables {
private final String numeroSerie;
    private final int nivelBateria;

    // Constructor para inicializar los datos requeridos
    public CarritosDeGolf(String numeroSerie, int nivelBateria) {
        this.numeroSerie = numeroSerie;
        this.nivelBateria = nivelBateria;
    }

    @Override
    public int IndiceDeRiesgo() {
        // Ejemplo de lógica: el riesgo aumenta si la batería es muy baja
        return (nivelBateria < 15) ? 10 : 2;
    }

    @Override
    public String ReporteDeSeguridad() {
        return "Carrito Serie: " + numeroSerie + " - Nivel de Batería: " + nivelBateria + "%";
    }
}