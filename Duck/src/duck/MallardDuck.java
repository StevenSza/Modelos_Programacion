/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duck;

import fly.FlyBehavior;
import quack.QuackBehavior;

/**
 *
 * @author Estudiantes
 */
public class MallardDuck extends Duck{
    FlyBehavior flybehavior;
    QuackBehavior quackbehavior;

    public MallardDuck(FlyBehavior flybehavior, QuackBehavior quackbehavior) {
        this.flybehavior = flybehavior;
        this.quackbehavior = quackbehavior;
    }

    @Override
    public void display() {
        System.out.println("Soy un MallardDuck");
    }



   
    
    
    
    
    
}
