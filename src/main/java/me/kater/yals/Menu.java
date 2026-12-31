package me.kater.yals;

import static me.kater.yals.tools.Color.*;
import me.kater.yals.tools.Player;

import java.util.Scanner;

public class Menu {

    public static void menu(Player player) {
        Scanner scanner = new Scanner(System.in);
       

        while(true){
            var input = scanner.nextLine();
            switch(input) {
                case("1") -> {GameLoop.gameLoop(player);}
                case("2") -> {System.exit(0);}
            }
        }
    }
}
