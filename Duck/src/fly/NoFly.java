/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fly;

/**
 *
 * @author Estudiantes
 */
public class NoFly implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("No puede volar");    
    }
    
}
