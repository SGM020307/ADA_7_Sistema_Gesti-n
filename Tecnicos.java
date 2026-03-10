/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public class Tecnicos extends Trabajadores{
    private String Especialidad;

    public Tecnicos(String Nombre, int ID, int SalarioBase, String Especialidad) {
        super(Nombre, ID, SalarioBase);
        this.Especialidad = Especialidad;
    }

    @Override
    public String toString() {
        return super.toString() + ", Especialidad: " + Especialidad;
    }
}
