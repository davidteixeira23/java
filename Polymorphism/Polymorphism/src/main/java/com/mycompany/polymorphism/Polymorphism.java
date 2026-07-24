/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.polymorphism;

/**
 *
 * @author David
 */
public class Polymorphism {

    public static void main(String[] args) {
  
    // the warrior will do the method that it´s with inheritance 
    Warrior warrior = new Warrior();
    warrior.attack();
    
    // the wizard´ll do the same method, but with the polymorphism the result´ll be different
    Wizard wizard = new Wizard();
    wizard.attack();
    }
}
