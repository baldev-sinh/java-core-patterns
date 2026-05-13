package com.baldev.patterns.builder.exercise2;

import java.util.List;

public class HttpRequest {
    private final String url;
    private final String method;
    private final List<String> headers;
    private final String body;
    private final int timeout;


    public HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.body = builder.body;
        this.timeout = builder.timeout;
    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", method='" + method + '\'' +
                ", headers=" + headers +
                ", body='" + body + '\'' +
                ", timeout=" + timeout +
                '}';
    }

    public static class Builder{
        private  String url;
        private  String method;
        private  List<String> headers;
        private  String body;
        private  int timeout;

        public Builder(String url, String method) {
            this.url = url;
            this.method = method;
        }

        public Builder headers(List<String> headers){
            this.headers = headers;
            return this;
        }

        public Builder timeout(int timeout){
            this.timeout = timeout;
            return this;
        }

        public Builder body(String body){
            this.body = body;
            return this;
        }

        public HttpRequest build(){
            return new HttpRequest(this);
        }

    }
}
