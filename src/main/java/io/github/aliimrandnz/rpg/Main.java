package io.github.aliimrandnz.rpg;

import io.github.aliimrandnz.rpg.characters.GameCharacter;
import io.github.aliimrandnz.rpg.items.Inventory;
import io.github.aliimrandnz.rpg.items.Item;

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

        Inventory inv = new Inventory(3);
        System.out.println(inv.add(new Item("Sword", 50)));
        System.out.println(inv.add(new Item("Shield", 30)));
        System.out.println(inv.add(new Item("Potion", 10)));
        System.out.println(inv.add(new Item("Bow", 40)));
        System.out.println(inv.getSize());
        System.out.println(inv.totalValue());
        System.out.print(inv.listItems());
        System.out.println(GameCharacter.getCount());

        party[0].getInventory().add(new Item("Sword", 50));
        party[0].getInventory().add(new Item("Potion", 10));
        System.out.print(party[0].getInventory().listItems());


    }
}