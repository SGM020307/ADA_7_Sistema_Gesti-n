/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public class AventuraCuantica {
    public static void main(String[] args) {

        SeccionTematica zonaCiberpunk = new SeccionTematica("Zona Ciberpunk");
        SeccionTematica zonaJurasica = new SeccionTematica("Zona Jurasica");
        // Agregación de trabajadores
        Trabajadores t1 = new Tecnicos("Andres", 101, 3000, "Mecanico");
        zonaCiberpunk.contratarPersonal(t1);
        Trabajadores t2 = new Operadores("Maria", 101, 3000,2);
        zonaJurasica.contratarPersonal(t2);


        // Polimorfismo en atracciones
        Atracciones mRusa1 = new MontRusa("El Rayo UV", 20, 120.5, 500.0);
        Atracciones simulador1 = new SimuladorVR("Viaje al espacio", 10, "v2.1.0");
        Atracciones mRusa2 = new MontRusa("Pangea Express", 20, 120.5, 500.0);
        Atracciones simulador2 = new SimuladorVR("Jurassic Rift", 10, "v4.2.0");
        
        zonaCiberpunk.añadirAtraccion(mRusa1);
        zonaCiberpunk.añadirAtraccion(simulador1);
        zonaJurasica.añadirAtraccion(mRusa2);
        zonaJurasica.añadirAtraccion(simulador2);

        // Requerimiento central: Arrancar todo con un comando
        zonaCiberpunk.arrancarTodoElSector();
        zonaJurasica.arrancarTodoElSector();
        
        // Ejemplo de auditoría en Carritos de Golf
        CarritosDeGolf carrito = new CarritosDeGolf("SN-998", 85);
        System.out.println("Riesgo del carrito: " + carrito.IndiceDeRiesgo());
    }
}

