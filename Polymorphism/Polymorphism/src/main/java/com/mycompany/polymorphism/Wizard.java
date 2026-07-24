/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.polymorphism;

/**
 *
 * @author David
 */
public class Wizard extends Character {
    int x;
    
    // in this case, if I put the Override so than the method start to be a inheritance of the Character.
    // if I remove the "Override" so the method start to be of the Character.
    @Override
    public void attack () {
        System.err.println("Mwahahahaha");
        
          if (x ==0){
    System.out.println("Now, I´ll turn you int a frog, MWAAAAHAHAHAHAH");
    }else {
        System.err.println("I´ll come back");
    }
    

        
    }
}
