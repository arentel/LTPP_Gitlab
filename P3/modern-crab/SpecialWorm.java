import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

import java.util.Random;
/**
 * Write a description of class SpecialWorm here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SpecialWorm extends Actor
{
    private int velocidad = 2;
    /**
     * Act - do whatever the SpecialWorm wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public SpecialWorm(){
        setImage(new GreenfootImage(getImage()));
    }
    public void act()
    {
        // Add your action code here.
        setLocation(getX() + velocidad, getY());
        if(getX() <= 5 || getX() >= getWorld().getWidth() - 5){
            velocidad = -velocidad;
            getImage().mirrorHorizontally();
            if(Greenfoot.getRandomNumber(100) < 25){
                turn(90);
            }
        }   
    }
}