package me.kater.yals;

import me.kater.yals.tools.Player;

public class Main {
    public static void main(String[] args) {

         Player player = new Player(100, 100);

        Intro.intro();
        Menu.menu(player);

    }
}
