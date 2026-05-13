package com.baldev.patterns.flyweight.exercise1;

public class Main {
    public static void main(String[] args) {
        CharacterStyle blackArial =  CharacterStyleFactory.getStyle("Arial", 12, "Black");
        Character c1 = new Character('H', 1, 1, blackArial);
        Character c2 = new Character('E', 1, 2, blackArial);
        Character c3 = new Character('L', 1, 3, blackArial);
        Character c4 = new Character('L', 1, 4, blackArial);
        Character c5 = new Character('O', 1, 5, blackArial);

        c1.draw();
        c2.draw();
        c3.draw();
        c4.draw();
        c5.draw();
    }
}
