package com.baldev.patterns.builder;

public class User {
    private final String name;
    private final String email;
    private final int age;
    private final String city;
    private final boolean admin;
    private final String role;

    public User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.city = builder.city;
        this.admin = builder.admin;
        this.role = builder.role;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                ", admin=" + admin +
                ", role='" + role + '\'' +
                '}';
    }

    public static class Builder{
        private String name;
        private String email;
        private int age;
        private String city;
        private boolean admin;
        private String role;

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder email(String email){
            this.email = email;
            return this;
        }

        public Builder age(int age){
            this.age = age;
            return this;
        }

        public Builder city(String city){
            this.city = city;
            return this;
        }

        public Builder admin(boolean admin){
            this.admin = admin;
            return this;
        }

        public Builder role(String role){
            this.role = role;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }
}
