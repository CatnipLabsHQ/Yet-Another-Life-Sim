package me.kater.yals;

import static me.kater.yals.tools.Color.*;

public class Intro {

    public static void intro() {
 
        String[] logo = { ANSI_BLUE + " ▄   ▄▄▄▄     ▄▄▄▄▄▄                                                 ",
                      ANSI_BLUE + " ▀██████▀    █▀ ██                                                   ",
                      ANSI_BLUE + "   ██           ██                                                   ",
                      ANSI_BLUE + "   ██           ██                                                   ",
                      ANSI_BLUE + "   ██           ██                                                   ",
                      ANSI_BLUE + "   ▀█████ ██  ▄▄██▄▄                                                 ",
                      "                                                                                 ",
                      ANSI_PURPLE + "   ▄▄▄▄▄▄                ▄   ▄▄▄▄ ▄▄                                ",
                      ANSI_PURPLE + "  █▀ ██                  ▀██████▀  ██                               ",
                      ANSI_PURPLE + "     ██       ▀▀           ██      ██ ▀▀       ▄▄           ▄       ",
                      ANSI_PURPLE + "     ██ ▄███▄ ██ ▄███▄     ██      ██ ██ ▄███▀ ██ ▄█▀ ▄█▀█▄ ████▄   ",
                      ANSI_PURPLE + "     ██ ██ ██ ██ ██ ██     ██      ██ ██ ██    ████   ██▄█▀ ██      ",
                      ANSI_PURPLE + "     ██▄▀███▀▄██▄▀███▀     ▀█████ ▄██▄██▄▀███▄▄██ ▀█▄▄▀█▄▄▄▄█▀      ",
                      ANSI_PURPLE + " ▄   ██       ██                                                    ",
                      ANSI_PURPLE + " ▀████▀     ▀▀▀                                                     ",
                      ANSI_RESET
        }; 

        System.out.print(ANSI_CLEAR);

        for(String  x : logo ) {
            System.out.println(x);

            try { Thread.sleep(50);}
            catch (Exception e) {System.out.println(ANSI_RED + "Error Intro" + ANSI_RESET);}
        }

        try { Thread.sleep(1000);}
        catch (Exception e) {System.out.println(ANSI_RED + "Error Intro" + ANSI_RESET);}

        System.out.print(ANSI_CLEAR);
    }
}
