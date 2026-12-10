package tamagotchi;

import java.util.Scanner;

public class Game {
    private Scanner scanner = new Scanner(System.in);
    private Pet pet;

    public void start() {
        System.out.println("Name your pet: ");
        String name = scanner.nextLine();
        System.out.println("Choose a breed: ");
        System.out.println("1 - cat");
        System.out.println("2 - dog");
        System.out.println("3 - bird");
        int breed = scanner.nextInt();
        this.pet = new Pet(name,breed);

        while (pet.isAlive()){
            pet.printStatus();
            System.out.println("Choose, how do you want to hang out with your "+name);
            System.out.println("1 - feed");
            System.out.println("2 - sleep");
            System.out.println("3 - play");
            System.out.println("Exit");
            int choice = scanner.nextInt();
            switch (choice){
                case 1 -> pet.feed();
                case 2 -> pet.sleep();
                case 3 -> pet.play();
                case 4 -> System.out.println("See you next time! I hope you had a good time :)");
                default -> System.out.println("Invalid option");
            }
        }
        pet.printStatus();
        System.out.println("Game over! Rest in peace "+pet.getName());
    }

    static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}
