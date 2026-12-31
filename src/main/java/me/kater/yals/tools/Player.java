package me.kater.yals.tools;

public class Player {

    private int money;

    private int energy;
    private int maxEnergy = 100;

    /*
     * MONEY
     */

    public Player(int startMoney, int startEnergy) {
        this.money = startMoney;
        this.energy = startEnergy;
    }

    public boolean gainMoney(int amount) {
        if(amount <= 0) {return false;}
        this.money += amount;
        return true;
    }

    public boolean loseMoney(int amount) {
        if(amount <= 0 || amount > this.money) {return false;}
        this.money -= amount;
        return true;
    }

    public int getMoney() {
        return money;
    }

    /*
     * ENERGY
     */

    public boolean gainEnergy(int amount) {
        if(amount <= 0) {return false;}
        this.energy += amount;
        if(this.energy > maxEnergy) {this.energy = maxEnergy;}
        return true;
    }

    public boolean loseEnergy(int amount) {
        if(amount <= 0 || amount > this.energy) {return false;}
        this.energy -= amount;
        return true;
    }

    public int getEnergy() {
        return energy;
    } 
}
