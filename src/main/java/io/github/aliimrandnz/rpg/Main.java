package io.github.aliimrandnz.rpg;

import io.github.aliimrandnz.rpg.characters.GameCharacter;

public class Main {
    public static void main(String[] args) {
        GameCharacter[] party = new GameCharacter[3];
        party[0] = new GameCharacter("Ali", 100, 10);
        party[1] = new GameCharacter("Goblin");

        for(int i=0;i< party.length;i++) {
            if (party[i] != null) {
                party[i].printStatus();
            }
        }
        party[0].attack(party[1]);
        party[0].attack(party[1]);
        party[0].printStatus();
        party[1].printStatus();
        GameCharacter.strongest(party).printStatus();


    }
}