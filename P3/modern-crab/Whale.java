import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Whale here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Whale extends Actor
{
    /**
     * Act - do whatever the Whale wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int wormsEaten = 0;
    private int specialWormsEaten = 0;
    private int totalEaten = 0;
    public Whale(){
        setImage(new GreenfootImage(getImage())); 
    }
    
    public void act()
    {
        // Add your action code here.
        totalEaten = wormsEaten + specialWormsEaten;
        move(4);
        if(Greenfoot.getRandomNumber(100) < 10){
            turn(Greenfoot.getRandomNumber(90) - 45);
        }
        
        if(getX() <= 5 || getX() >= getWorld().getWidth() - 5){
            turn(180);
        }
        
        if(getY() <= 5 || getX() >= getWorld().getHeight() - 5){
            turn(180);
        }
        
        if(foundWorm()){
            eatWorm();
        }
        
        if(foundSWorm()){
            eatSWorm();
        }
        
        if(foundCrab()){
            eatCrab();
        }
        
        if(foundLang()){
            eatLang();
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
    
    public boolean foundLang(){
        Actor lang = getOneObjectAtOffset(0, 0, Langosta.class);
        if(lang != null){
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
            GreenfootImage img = new GreenfootImage(getImage()); 
            img.scale(img.getWidth() + 10, img.getHeight() + 10);
            setImage(img);
            specialWormsEaten += 1;
        }
    }
    
    public void eatCrab(){
        Actor crab = getOneObjectAtOffset(0, 0, Crab.class);
        if(crab != null){
            getWorld().removeObject(crab);
            getWorld().showText("Whale wins", 280, 20);
            Greenfoot.stop();
        }
    }
    
    public void eatLang(){
        Actor lang = getOneObjectAtOffset(0, 0, Langosta.class);
        if(lang != null){
            getWorld().removeObject(lang);
            GreenfootImage img = new GreenfootImage(getImage()); 
            img.scale(img.getWidth() * 2, img.getHeight() * 2);
            setImage(img);
        }
    }
    
    public int getWhaleCount(){
        return totalEaten;
    }
}