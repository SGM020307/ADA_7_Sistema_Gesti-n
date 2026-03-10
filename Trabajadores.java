/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public abstract class Trabajadores {
    protected String Nombre;
    protected int ID;
    protected int SalarioBase;

    
    public Trabajadores(String Nombre, int ID, int SalarioBase){
    this.Nombre = Nombre;
    this.ID = ID;
    this.SalarioBase = SalarioBase;
    }

    @Override
    public String toString() {
        return "Nombre: " + Nombre + ", ID: " + ID + ", Salario Base: $" + SalarioBase;
    }
}

