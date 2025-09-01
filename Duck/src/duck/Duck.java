
package duck;

import fly.FlyBehavior;
import quack.QuackBehavior;

/**
 *
 * @author Estudiantes
 */
public abstract class Duck {

    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;
    public abstract void display();
    
    public Duck(){}
    
    public void performFly(){
        flyBehavior.fly();
    }
    
    public void perfomQuack(){
        quackBehavior.hacerQuack();
    }
    
    public void peformSwin(){
        System.out.println("Todos los patos pueden nadar");
    }
}
