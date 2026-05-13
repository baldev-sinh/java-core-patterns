package com.baldev.patterns.builder.exericise;

public class Test {

    public static void main(String[] args) {


        HttpClient client = new HttpClient.HttpClientBuilder()
                .method("POST")
                .body("{}")
                .secure("baldev", "baldevpass")
                .build();

        System.out.println(client);
    }
}
