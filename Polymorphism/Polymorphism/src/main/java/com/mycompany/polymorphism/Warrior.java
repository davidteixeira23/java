/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polymorphism;

/**
 *
 * @author David
 */
// I set the "extends Character" so now the inheritance is applied int this class
public class Warrior extends Character{
     int x;
    
   // the "@Override" will overwrite the inheritance of  the "exteds Character"
    @Override
    public void attack (){
    System.out.println("HAAAAA, I´M THE WARRIOR");
   
    if (x ==0){
    System.out.println("you´re too strong for me, but the good always wins");
    }else {
        System.err.println("You´re Strong, but the good always wins");
    }
    }
   
    
    
    
}
