import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Crab extends Actor
{
    /**
     * Act - do whatever the Crab wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int seconds = 60;
    private int timer = 0;
    private int wormsEaten = 0;
    private int specialWormsEaten = 0;
    private static int totalWormsEaten = 0;
    public void act() 
    {     
        getWorld().showText(null, getX(), getY());
        totalWormsEaten = wormsEaten + specialWormsEaten;
        move(4);
        if(Greenfoot.isKeyDown("left")){
            turn(-4);
        }
        if(Greenfoot.isKeyDown("right")){
            turn(4);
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
    }  
    
    public boolean foundWorm(){
        Actor worm = getOneObjectAtOffset(0,0, Worm.class);
        if(worm != null){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean foundSWorm(){
        Actor sWorm = getOneObjectAtOffset(0,0, SpecialWorm.class);
        if(sWorm != null){
            return true;
        }else{
            return false;
        }
    }
    
    public void eatWorm(){
        Actor worm = getOneObjectAtOffset(0,0, Worm.class);
        if(worm != null){
            getWorld().removeObject(worm);
            wormsEaten += 1;
        }
        
    }
    
    public void eatSWorm(){
        Actor sWorm = getOneObjectAtOffset(0,0, SpecialWorm.class);
        if(sWorm != null){
            getWorld().removeObject(sWorm);
            seconds += Greenfoot.getRandomNumber(5);
            specialWormsEaten += 1;
        }
    }
    
    public int getCrabCount(){
        return totalWormsEaten;
    }
}
