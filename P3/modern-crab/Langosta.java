import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

import java.util.Random;
/**
 * Write a description of class Langosta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

public class Langosta extends Actor
{
    /**
     * Act - do whatever the Langosta wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int seconds = 60;
    private int timer = 0;
    private int wormsEaten = 0;
    private int specialWormsEaten = 0;
    private int totalWormsEaten = 0;
    public void act()
    {
        // Add your action code here.
        getWorld().showText(null, getX(), getY());
        totalWormsEaten = wormsEaten + specialWormsEaten;
        move(4);
        if(Greenfoot.getRandomNumber(100) < 10){
            turn(Greenfoot.getRandomNumber(90) - 45);
        }
        if(getX() <= 5 || getX() >= getWorld().getWidth() - 5){
            turn(180);
        }
        if(getY() <= 5 || getY() >= getWorld().getWidth() - 5){
            turn(180);
        }
        
        timer++;
        if(timer % 55 == 0){
            seconds--;
        }
        
        getWorld().showText("" + totalWormsEaten, getX(), getY());
        
        if(foundWorm()){
            eatWorm();
        }
        if(foundSWorm()){
            eatSWorm();
        }
        
        if(foundCrab()){
            eatCrab();
        }
        
        
    }
    
    public boolean foundWorm(){
        Actor worm = getOneObjectAtOffset(0, 0, Worm.class);
        if(worm != null){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean foundSWorm(){
        Actor sWorm = getOneObjectAtOffset(0, 0, SpecialWorm.class);
        if(sWorm != null){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean foundCrab(){
        Actor crab = getOneObjectAtOffset(0, 0, Crab.class);
        if(crab != null){
            return true;
        }else{
            return false;
        }
    }
    
    public void eatWorm(){
        Actor worm = getOneObjectAtOffset(0, 0, Worm.class);
        if(worm != null){
            getWorld().removeObject(worm);
            wormsEaten += 1;
        }
    }
    
    public void eatSWorm(){
        Actor sWorm = getOneObjectAtOffset(0, 0, SpecialWorm.class);
        if(sWorm != null){
            getWorld().removeObject(sWorm);
            seconds += Greenfoot.getRandomNumber(5);
            specialWormsEaten += 1;
        }
    }
    
    public void eatCrab(){
        Actor crab = getOneObjectAtOffset(0, 0, Crab.class);
        if(crab != null){
            Greenfoot.playSound("/Users/adrianrenardtello/Desktop/26-27/Practiques/P3_Recursos/modern-crab/sounds/eating.wav");
            getWorld().removeObject(crab);
            getWorld().showText("Langosta wins", 280, 20);
            Greenfoot.stop();
        }
    }
    
    public int getLangostaCount(){
        return totalWormsEaten;
    }
}