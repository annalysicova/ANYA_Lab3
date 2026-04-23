package org.example.MissionRelated;

public class Technique {
    String name;
    String type;
    String owner;
    int damage;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", Type: " + type +
                ", Owner: " + owner +
                ", Damage: " + damage;
    }

}
