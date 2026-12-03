package io.github.aliimrandnz.rpg.characters;

public class GameCharacter {
    String name;
    int hp;
    int maxHp;
    int attackPower;

    public GameCharacter(String name, int maxHp, int attackPower){
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
        this.attackPower = attackPower;
    }
    public GameCharacter(String name){
        this.name = name;
        maxHp = 100;
        hp = maxHp;
        attackPower = 10;
    }

    public boolean isAlive(){
        if(hp>0){
            return true;
        }
        return false;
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

    public int getHp(){
        return hp;
    }

    public void attack(GameCharacter target){
        target.takeDamage(attackPower);
        System.out.println(name + " attacks " + target.name + " for " + this.attackPower + " damage");
    }

    public void printStatus(){
        System.out.println(name + ": " +  hp+"/"+maxHp + " HP");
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
