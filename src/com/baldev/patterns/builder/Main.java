package com.baldev.patterns.builder;

public class Main {
    public static void main(String[] args) {

        User user = new User.Builder()
                .name("baldev")
                .email("baldev@gmail.com")
                .admin(true)
                .city("Baroda")
                .role("Admin")

                .build();

        System.out.println(user);
    }
}
