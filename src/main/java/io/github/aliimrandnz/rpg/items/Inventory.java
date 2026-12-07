package io.github.aliimrandnz.rpg.items;

public class Inventory {
    private Item[] items;
    private int size;

    public Inventory(int capacity){
        items = new Item[capacity];
    }

    public boolean add(Item item){
        if(size != items.length){
            items[size] = item;
            size++;
            return true;
        }
        return false;
    }

    public int getSize(){
        return size;
    }

    public int totalValue(){
        int total = 0;
        for(int i=0; i<size;i++){
            total += items[i].getValue();
        }
        return total;
    }

    public String listItems(){
        StringBuilder list = new StringBuilder();
        for(int i=0; i<size;i++){
            list.append(items[i].getDescription());
            list.append("\n");
        }
        return list.toString();
    }
}
