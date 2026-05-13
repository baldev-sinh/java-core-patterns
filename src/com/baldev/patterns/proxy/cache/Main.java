package com.baldev.patterns.proxy.cache;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main   {
    public static void main(String[] args) {

        DocuementSevice service = new CachingDocumentProxy(new RealDocumentService());

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for(int i = 0; i < 5; i++){
            executor.submit(() -> {
                String result = service.getDocument("DOC-101");
                System.out.println(Thread.currentThread().getName() + " -> " + result);
            });
        }

        executor.shutdown();
    }
}
