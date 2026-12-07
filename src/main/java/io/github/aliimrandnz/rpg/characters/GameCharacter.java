package io.github.aliimrandnz.rpg.characters;

import io.github.aliimrandnz.rpg.items.Inventory;

public class GameCharacter {
    private String name;
    private int hp;
    private int maxHp;
    private int attackPower;

    private Inventory inventory;

    private static int count;

    public GameCharacter(String name, int maxHp, int attackPower){
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
        this.attackPower = attackPower;
        this.inventory = new Inventory(5);
        count++;
    }
    public GameCharacter(String name){
        this(name, 100, 10);
    }

    public boolean isAlive(){
        return hp > 0;
    }

    public void takeDamage(int amount){
        hp-=amount;
        if(hp<=0){
            hp = 0;
        }
    }

    public void heal(int amount){
        hp+=amount;
        if(hp>maxHp){
            hp=maxHp;
        }
    }
    public String getName(){
        return name;
    }

    public int getHp(){
        return hp;
    }

    public int getMaxHp(){
        return maxHp;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public static int getCount(){
        return count;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public void attack(GameCharacter target){
        target.takeDamage(attackPower);
        System.out.println(name + " attacks " + target.name + " for " + this.attackPower + " damage");
    }

    public void printStatus(){
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append(": ");
        sb.append(hp);
        sb.append("/");
        sb.append(maxHp);
        sb.append(" HP");
        System.out.println(sb.toString());
    }

    public static GameCharacter strongest(GameCharacter[] list){
        GameCharacter best = null;
        for(int i=0;i<list.length;i++){
            if(list[i]!= null){
                if(best == null || list[i].getHp()>best.getHp()){
                    best = list[i];
                }
            }
        }
        return best;
    }


}
