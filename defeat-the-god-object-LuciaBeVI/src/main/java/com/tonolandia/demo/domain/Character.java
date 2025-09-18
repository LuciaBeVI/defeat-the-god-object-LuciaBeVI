package com.tonolandia.demo.domain;

public abstract class Character {
    private final String name;
    private final String type;
    private int hp;

    public Character(String name, String type) {
        this.name = name;
        this.type = type;
        this.hp = 100;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getHp() { return hp; }

    public void receiveDamage(int damage) {
        this.hp = Math.max(0, hp - damage);
    }

    public void heal(int amount) {
        this.hp = Math.min(100, hp + amount);
    }
}