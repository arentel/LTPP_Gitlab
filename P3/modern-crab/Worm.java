import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Worm here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Worm extends Actor
{
    private int velocidad = 2;
    /**
     * Act - do whatever the Worm wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Worm(){
        setImage(new GreenfootImage(getImage()));
    }
    public void act()
    {

        // Add your action code here.
        move(velocidad);
        if (getX() <= 5 || getX() >= getWorld().getWidth() - 5){
            velocidad = - velocidad;
            getImage().mirrorHorizontally();
        }
    
    }   
}