package me.kater.yals;

import me.kater.yals.tools.Player;
import static me.kater.yals.tools.Color.*;

import java.util.Scanner;

public class GameLoop{

    public static void gameLoop(Player player)  {

        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println(ANSI_BLUE + "TEST" + ANSI_RESET);
            System.out.println(ANSI_GREEN + "Money: " + player.getMoney() + "$" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "Energy: " + player.getEnergy() + ANSI_RESET);

            var choice = scanner.nextLine();

            switch(choice) {
                case("1") -> {work(player);}
                case("2") -> {sleep(player);}
                case("3") -> {System.out.println("MENU"); Menu.menu(player);}

                default -> {System.out.print(ANSI_CLEAR);}
            }

        }

    }

    private static void work(Player player) {
        int workCost = 30;
   
        if(player.loseEnergy(workCost)) {
            player.gainMoney(50);     
        }
        else{
            System.out.print(ANSI_CLEAR);
            System.out.println("you are Tired you need some Rest");
        }
    }

    private static void sleep(Player player) {
        player.gainEnergy(20);
    }
}
