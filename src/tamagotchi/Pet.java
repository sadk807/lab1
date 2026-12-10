package tamagotchi;
import java.util.Scanner;

public class Pet {
    private String name;
    private String breed;
    private int hunger;
    private int energy;
    private int mood;

    public Pet(String name, int breedChoice) {
        this.name = name;
        if (breedChoice==1){
            this.breed="Cat";
            this.energy = 40;
            this.hunger = 20;
            this.mood = 40;
        } else if (breedChoice==2){
            this.breed="Dog";
            this.energy = 80;
            this.hunger = 30;
            this.mood = 70;
        } else if (breedChoice==3){
            this.breed="Bird";
            this.energy = 60;
            this.hunger = 50;
            this.mood = 85;
        }
    }

    private int range(int value) {
        return Math.max(0,Math.min(100,value));
    }

    public void feed(){
        this.hunger=range(this.hunger-15);
            System.out.println("\n" +
                    "ヽ(^。^)ノ");

    }
    public void sleep(){
        this.energy=range(this.energy+10);
        this.hunger=range(this.hunger+10);
        System.out.println("(-_-)zzz");
    }
    public void play(){
        this.mood=range(this.mood+5);
        this.energy=range(this.energy-5);
        this.hunger=range(this.hunger+10);
        System.out.println("ᕕ( ᐛ )ᕗ");
    }
    public boolean isAlive(){
        return hunger<100 && energy>0 && mood>0;
    }
    public void printStatus(){
        System.out.println("\nYour pet "+name+
                "\nHunger: "+ hunger+
                "\nEnergy: "+energy+
                "\nMood: "+mood);
    }
    public String getName(){
        return name;
    }
}
