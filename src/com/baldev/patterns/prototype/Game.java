package com.baldev.patterns.prototype;

public class Game implements Cloneable{
    private int id;
    private String name;
    private Membership membership;

    @Override
    protected Game clone() throws CloneNotSupportedException {
        Game cloned = (Game) super.clone();
        cloned.setMembership(new Membership()); // deep copy - for objects we need to map new object
        return cloned;
    }

    public Game() {
    }

    public Game(Game game) {
        this.id = game.id;
        this.name = game.name;
        this.membership = new Membership(); // deep copy
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", membership=" + membership +
                '}';
    }
}
