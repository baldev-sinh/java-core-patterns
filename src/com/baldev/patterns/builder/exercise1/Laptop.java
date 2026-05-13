package com.baldev.patterns.builder.exercise1;

public class Laptop {
    private final String brand;
    private final String ram;
    private String processor;
    private String storage;
    private String graphicsCard;
    private String touchScreen;

    public Laptop(Builder builder) {
        this.brand = builder.brand;
        this.ram = builder.ram;
        this.processor = builder.processor;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.touchScreen = builder.touchScreen;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "brand='" + brand + '\'' +
                ", ram='" + ram + '\'' +
                ", processor='" + processor + '\'' +
                ", storage='" + storage + '\'' +
                ", graphicsCard='" + graphicsCard + '\'' +
                ", touchScreen='" + touchScreen + '\'' +
                '}';
    }

    public static class Builder{
        private  String brand;
        private  String ram;
        private String processor;
        private String storage;
        private String graphicsCard;
        private String touchScreen;

        public Builder(String brand, String ram) {
            this.brand = brand;
            this.ram = ram;
        }

        public Builder brand(String brand){
            this.brand = brand;
            return this;
        }
        public Builder ram(String ram){
            this.ram = ram;
            return this;
        }
        public Builder processor(String processor){
            this.processor = processor;
            return this;
        }
        public Builder storage(String storage){
            this.storage = storage;
            return this;
        }
        public Builder graphicsCard(String graphicsCard){
            this.graphicsCard = graphicsCard;
            return this;
        }
        public Builder touchScreen(String touchScreen){
            this.touchScreen = touchScreen;
            return this;
        }
        public Laptop build(){
            return new Laptop(this);
        }



    }
}
