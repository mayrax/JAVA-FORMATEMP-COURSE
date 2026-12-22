package main;

import entity.VideogiocoCompetitivo;
import entity.VideogiocoRpg;

public class Main {

    public static void main(String[] args) {

        VideogiocoRpg rpg = new VideogiocoRpg("The Witcher 3", 39.99, 18, 100, 80);
        VideogiocoCompetitivo comp = new VideogiocoCompetitivo("FIFA", 69.99, 3, 1500);

        rpg.gioca();
        comp.gioca();
        comp.sfida();

        System.out.println(rpg);
        System.out.println(comp);
    }
}