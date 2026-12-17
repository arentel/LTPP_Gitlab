import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

import java.util.Random;
/**
 * Write a description of class CrabWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CrabWorld extends World
{
    int nWorms = Greenfoot.getRandomNumber(11);
    int nSWorms = Greenfoot.getRandomNumber(11);
    /**
     * Constructor for objects of class CrabWorld.
     * 
     */
    private int timer = 0;
    private int seconds = 60;
    private Crab c1;
    private Langosta l1;
    private Whale w1;
    public CrabWorld()
    {    
        super(560, 560, 1);  
        c1 = new Crab();
        addObject(c1, 280, 280);
        l1 = new Langosta();
        addObject(l1, aleaPosX(), aleaPosY());
        w1 = new Whale();
        addObject(w1, aleaPosX(), aleaPosY());
        randomWorms();
        randomSWorms();
    }
    
    public void act(){
        timer++;
        if(timer % 55 == 0){
            seconds--;
        }
        
        showText("Timer: " + seconds, 50, 20);
        int crabNum = c1.getCrabCount();
        int langNum = l1.getLangostaCount();
        int whaleNum = w1.getWhaleCount();
        
        if(totalWorms() == crabNum + langNum + whaleNum|| seconds == 0){
            if(crabNum > langNum && crabNum > whaleNum){
                showText("Crab wins", 280, 20);
                Greenfoot.stop();
            }else if(crabNum < langNum && langNum > whaleNum){
                showText("Langosta wins", 280, 20);
                Greenfoot.stop();
            }else if(crabNum == langNum && crabNum == whaleNum && langNum == whaleNum) {
                showText("Tie", 280, 20);
                Greenfoot.stop();
            }
        }
    }
    
    public int getNumWorms(){
        return nWorms;
    }
    
    public int getNumSWorms(){
        return nSWorms;
    }
    
    public int totalWorms(){
        return nWorms + nSWorms;
    }
    
    public void randomWorms(){
        for(int i = 0; i < nWorms; i++){
            Worm w = new Worm();
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
            addObject(w, x, y);
        }
    }
    
    public void randomSWorms(){
        for(int i = 0; i < nSWorms; i++){
            SpecialWorm w = new SpecialWorm();
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
            addObject(w, x, y);
        }
    }
    
    public int aleaPosX(){
        return Greenfoot.getRandomNumber(500);
    }
    
    public int aleaPosY(){
        return Greenfoot.getRandomNumber(500);
    }
    
}
