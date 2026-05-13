package com.baldev.patterns.builder.exercise2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> headers = new ArrayList<>();
        headers.add("Authorization");
        headers.add("text/html");

        HttpRequest request = new HttpRequest.Builder("http://api.nx.com/test", "GET")
                .headers(headers)
                .timeout(1000)
                .body("{'test': true}")
                .build();

        System.out.println(request);
    }
}
