/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aventuracuantica;

/**
 *
 * @author PC-GAME-0624
 */
public class Operadores extends Trabajadores{
    private int NivelCertificacion;

    public Operadores(String Nombre, int ID, int SalarioBase, int NivelCertificacion) {
        super(Nombre, ID, SalarioBase);
        this.NivelCertificacion = NivelCertificacion;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Nivel de Certificacion: " + NivelCertificacion;
    }
}
