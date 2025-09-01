/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import duck.Duck;
import duck.MallardDuck;
import fly.FlyBehavior;
import fly.FlyRocketPowered;
import fly.NoFly;
import quack.MuteQuack;
import quack.Quack;
import quack.QuackBehavior;

/**
 *
 * @author Estudiantes
 */
public class Main {
    
    
    public static void main(String[] args) {
     FlyBehavior fly1 = new FlyRocketPowered();
     QuackBehavior quack1 = new MuteQuack();
        
     Duck duck1 = new MallardDuck(fly1, quack1);
     duck1.perfomQuack();
     duck1.performFly();
     duck1.display();
              
     FlyBehavior fly2 = new NoFly();
     
     
     
     
    }

    
    
}
