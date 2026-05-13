package com.baldev.patterns.factory.assignment;

public class PersonStore {
    public void getPerson(String type){
        Person person = PersonFactory.createPerson(type);
        person.wish();
    }
}
